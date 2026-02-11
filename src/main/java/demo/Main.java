package demo;

import dagger.Component;

public class Main {

    @Component(modules = HelloWorldModule.class) // реализация в HelloWorldModule.java
    interface HelloWorldComponent {
        HelloWorld helloWorld(); // HelloWorld - интерфейс c функцией getMessage()
    }

    public static void main(String[] args) throws Exception {
        System.out.println("=========================================");
        // DaggerMain_HelloWorldComponent is
        //    GENERATED class by interface HelloWorldComponent and HelloWorldModule
        HelloWorldComponent daggerGeneratedComponent = DaggerMain_HelloWorldComponent.builder().build();

        HelloWorld helloWorld = daggerGeneratedComponent.helloWorld();
        System.out.println(helloWorld.getMessage());
    }
}
