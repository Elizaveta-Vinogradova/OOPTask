package ru.oop.transport;

import ru.oop.common.Positioned;
import ru.oop.common.Position;


/**
 * Интерфейс для реализации транспортов
 */
public interface Transport extends Positioned {

    /**
     * Метод для продвижения транспорта
     * @param previous - предыдущая позиция
     * @param next - нужная позиция
     */
    void transport(Position previous, Position next);

    /**
     * Просчитывает до какой точки он может доехать
     * @param next - нужная позиция
     * @return позицию, до которой транспорт может доехать
     */
    Position calculateNewPosition(Position next);

    /**
     * Просчитывает, из какой точки он может поехать
     * @param currentPosition - точка, в которой находится объект
     * @return позицию, из которой транспорт может выехать
     */
    Position calculateStartingPoint(Position currentPosition);
}
