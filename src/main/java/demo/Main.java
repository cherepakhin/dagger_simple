package demo;

import dagger.Component;

public class Main {

    // @Module в HelloWorldModule.java представляет класс-посредник,
    // который предоставляет класс, реализующий интерфейс HelloWorld
    @Component(modules = HelloWorldModule.class)
    interface HelloWorldComponent {
        HelloWorld helloWorld(); // HelloWorld - интерфейс c функцией getMessage()
    }

    public static void main(String[] args) throws Exception {
        System.out.println("=========================================");
        // DaggerMain_HelloWorldComponent is
        //    GENERATED class by interface HelloWorldComponent and HelloWorldModule
        HelloWorldComponent daggerGeneratedComponent = DaggerMain_HelloWorldComponent.builder().build();

        // получаем объект с интерфейсом HelloWorld
        HelloWorld helloWorld = daggerGeneratedComponent.helloWorld();
        System.out.println(helloWorld.getMessage());
    }
}
