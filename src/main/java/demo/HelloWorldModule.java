package demo;

import dagger.Module;
import dagger.Provides;

// Модуль (@Module) (класс-посредник) ПРЕДОСТАВЛЯЕТ (@Provides) реализацию интерфейса HelloWorld
@Module
public class HelloWorldModule {
// 1. Классическая реализация предоставления через класс:
    @Provides
    HelloWorld provideHelloWorld() {
        return new HelloWorldImpl(); // Возвращаем экземпляр реализации
    }

    private class HelloWorldImpl implements HelloWorld {
        @Override
        public String getMessage() {
            return "Hello World";
        }
    }

// 2. Или через лямбда-выражение:
//    @Provides
//    HelloWorld provideHelloWorld() {
//        return () -> "Hello World"; // Возвращаем лямбда-выражение
//    }
}
