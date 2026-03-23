package ru.shift.geometry;

import java.util.Arrays;

/* Структура данных для хранения параметров геометрических фигур.

1. isNumsEmpty() - возвращает, пустое ли количество объектов у числовых(double) параметров.
То есть, если у нас вдруг появится еще Map<String,String> для условного цвета, будет добавлен isMapEmpty()

2. sizeNumsParams() - возвращает количество числовых параметров.
В будущем может появиться и sizeStringParams() для строковых параметров.

3. getFromNums() - взять числовое значение по индексу. Аналогично get() у других структур.
Но просто get() нелогично, т.к. наша структура данных составная и может иметь другие типы данных.

4. Геттер numbersParams() возвращает copyOf, чтобы наша структура данных была иммутабельна.
Можно без этого, но в пределах кода можно было бы незаметно изменить параметр. Операция дороже, но безопаснее.

 */
public record GeometryParams(double[] numbersParams) {


    // копирование для иммутабельности, операция недорогая в этом контексте, но можно избежать изменения вне программы
    @Override
    public double[] numbersParams(){
        return Arrays.copyOf(numbersParams, numbersParams.length);
    }

    public boolean isNumsEmpty(){
        return numbersParams.length == 0;
    }

    public double getFromNums(int index) {
        return numbersParams[index];
    }
}