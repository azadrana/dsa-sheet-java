/*
 * Reflection + custom annotations: how frameworks like Spring, JUnit and Hibernate
 * "magically" find your @Component, @Test or @Column.
 * Here we build a tiny validator driven by annotations.
 */
import java.lang.annotation.*;
import java.lang.reflect.*;
import java.util.*;

public class ReflectionAnnotationsDemo {

    // ---------- Custom annotations ----------
    @Retention(RetentionPolicy.RUNTIME)     // keep it at runtime so reflection can read it
    @Target(ElementType.FIELD)              // can only be placed on fields
    @interface NotBlank {
        String message() default "must not be blank";
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.FIELD)
    @interface Min {
        int value();
        String message() default "is too small";
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.METHOD)
    @interface RunOnStartup { }

    static class UserForm {
        @NotBlank(message = "name is required")
        private String name;

        @Min(value = 18, message = "age must be at least 18")
        private int age;

        private String nickname;            // no annotation -> not validated

        UserForm(String name, int age) { this.name = name; this.age = age; }

        @RunOnStartup
        public String warmUp() { return "cache warmed"; }

        public String notAnnotated() { return "skipped"; }

        private String secret() { return "private method called via reflection"; }
    }

    // ---------- A mini validation framework (like Jakarta Bean Validation) ----------
    static List<String> validate(Object object) throws IllegalAccessException {
        List<String> errors = new ArrayList<>();
        for (Field field : object.getClass().getDeclaredFields()) {
            field.setAccessible(true);                           // allow reading private fields
            Object value = field.get(object);

            NotBlank notBlank = field.getAnnotation(NotBlank.class);
            if (notBlank != null && (value == null || value.toString().isBlank())) {
                errors.add(notBlank.message());
            }
            Min min = field.getAnnotation(Min.class);
            if (min != null && ((Integer) value) < min.value()) {
                errors.add(min.message());
            }
        }
        return errors;
    }

    public static void main(String[] args) throws Exception {
        // 1. Inspect a class at runtime
        Class<?> clazz = UserForm.class;
        System.out.println("class: " + clazz.getSimpleName());                       // class: UserForm
        List<String> fieldNames = new ArrayList<>();
        for (Field f : clazz.getDeclaredFields()) fieldNames.add(f.getName() + ":" + f.getType().getSimpleName());
        System.out.println("fields: " + fieldNames);                                 // fields: [name:String, age:int, nickname:String]

        // 2. Annotation-driven validation
        System.out.println(validate(new UserForm("Asha", 21)));                      // []
        System.out.println(validate(new UserForm(" ", 15)));                         // [name is required, age must be at least 18]

        // 3. Call methods marked with @RunOnStartup (like @PostConstruct / @Test discovery)
        UserForm form = new UserForm("Ravi", 30);
        for (Method m : clazz.getDeclaredMethods()) {
            if (m.isAnnotationPresent(RunOnStartup.class)) {
                System.out.println(m.getName() + " -> " + m.invoke(form));           // warmUp -> cache warmed
            }
        }

        // 4. Create an object and call a private method by reflection (breaks encapsulation: use carefully)
        Constructor<?> constructor = clazz.getDeclaredConstructor(String.class, int.class);
        Object created = constructor.newInstance("Neha", 25);
        Method secret = clazz.getDeclaredMethod("secret");
        secret.setAccessible(true);
        System.out.println(secret.invoke(created));                                  // private method called via reflection

        // 5. Dynamic proxy: how Spring AOP adds behaviour around interface methods
        interface Greeter { String greet(String name); }
        Greeter real = name -> "Hello " + name;
        Greeter logged = (Greeter) Proxy.newProxyInstance(
                Greeter.class.getClassLoader(), new Class<?>[]{Greeter.class},
                (proxy, method, methodArgs) -> {
                    String result = (String) method.invoke(real, methodArgs);        // call the real object
                    return "[LOG before/after " + method.getName() + "] " + result;  // add behaviour around it
                });
        System.out.println(logged.greet("Asha"));                                    // [LOG before/after greet] Hello Asha
    }
}
