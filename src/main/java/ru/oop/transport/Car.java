package ru.oop.transport;

import ru.oop.common.Position;
import ru.oop.common.Positioned;

/**
 * Класс машина, который реализует интерфейс транспорта
 */
public class Car implements Transport{

    /**
     * Объект, который мы будем перевозить
     */
    public Positioned object;

    /**
     * Конструктор класса машины
     */
    public Car(Positioned object){
        this.object = object;
    }

    @Override
    public void transport(Position previous, Position next) {
    }

    @Override
    public Position calculateNewPosition(Position next) {
        return null;
    }

    @Override
    public Position calculateStartingPoint(Position currentPosition) {
        return null;
    }

    @Override
    public Position getPosition() {
        return null;
    }
}
