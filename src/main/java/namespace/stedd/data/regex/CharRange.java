package namespace.stedd.data.regex;

import namespace.stedd.data.Converter;
import namespace.stedd.data.adapter.Notify;
import namespace.stedd.data.lang.Alphabet;
import namespace.stedd.data.lang.Letter;
import namespace.stedd.data.lang.pack.RussianLetter;
import namespace.stedd.data.type.number.Range;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/**
 * Диапазон символов.
 * @author Namespace Stedd
 */
public class CharRange extends Range<Character> {

    /**
     * Расширенный алфавит для дополнительных букв (например, Ёё).
     */
    private final List<Character> extendedAlphabet;

    /**
     * Создание диапазона символов по умолчанию.
     * @author Namespace Stedd
     */
    public CharRange() {
        super();
        this.extendedAlphabet = new ArrayList<>();
    }

    /**
     * Создание диапазона числовых символов.
     * @author Namespace Stedd
     * @param a минимальная цифра
     * @param b максимальная цифра
     */
    public CharRange(int a, int b) {
        super((char) a, (char) b);
        this.extendedAlphabet = new ArrayList<>();
        this.digitCharsChecking(a, b);
    }

    /**
     * Создание диапазона буквенных символов.
     * @author Namespace Stedd
     * @param firstLetter первая буква
     * @param lastLetter последняя буква
     * @param isCapital показатель принадлежности буквы к заглавной
     */
    @Notify("Некоторые алфавиты могут содержать символы, выходящие за диапазон переданных first и last букв. Используйте конструктор с указанием алфавита, чтобы избежать потерь!")
    public CharRange(Letter firstLetter, Letter lastLetter, boolean isCapital) {
        super();
        this.extendedAlphabet = new ArrayList<>();
        this.letterCharsChecking(null, firstLetter, lastLetter, isCapital);
    }

    /**
     * Создание диапазона русско-буквенных символов (Буква Ё Matter!).
     * @author Namespace Stedd
     * @param firstLetter первая русская буква
     * @param lastLetter последняя русская буква
     * @param isCapital показатель принадлежности буквы к заглавной
     */
    public CharRange(RussianLetter firstLetter, RussianLetter lastLetter, boolean isCapital) {
        super();
        this.extendedAlphabet = new ArrayList<>();
        this.letterCharsChecking(Alphabet.Russian, firstLetter, lastLetter, isCapital);
    }

    /**
     * Создание диапазона буквенных символов.
     * @author Namespace Stedd
     * @param alphabet используемый алфавит
     * @param firstLetter первая буква
     * @param lastLetter последняя буква
     * @param isCapital показатель принадлежности буквы к заглавной
     */
    public CharRange(Alphabet alphabet, Letter firstLetter, Letter lastLetter, boolean isCapital) {
        super();
        this.extendedAlphabet = new ArrayList<>();
        this.letterCharsChecking(alphabet, firstLetter, lastLetter, isCapital);
    }

    /**
     * Создание диапазона числовых символов.
     * @author Namespace Stedd
     * @param a минимальная цифра
     * @param b максимальная цифра
     * @return диапазон символов
     */
    public static CharRange of(int a, int b) {
        return new CharRange(a, b);
    }

    /**
     * Создание диапазона числовых символов.
     * @author Namespace Stedd
     * @param firstLetter первая буква
     * @param lastLetter последняя буква
     * @param isCapital показатель принадлежности буквы к заглавной
     * @return диапазон символов
     */
    public static CharRange of(Letter firstLetter, Letter lastLetter, boolean isCapital) {
        return new CharRange(firstLetter, lastLetter, isCapital);
    }

    /**
     * Создание диапазона русско-буквенных символов (Буква Ё Matter!).
     * @author Namespace Stedd
     * @param firstLetter первая русская буква
     * @param lastLetter последняя русская буква
     * @param isCapital показатель принадлежности буквы к заглавной
     * @return диапазон символов
     */
    public static CharRange of(RussianLetter firstLetter, RussianLetter lastLetter, boolean isCapital) {
        return new CharRange(firstLetter, lastLetter, isCapital);
    }

    /**
     * Создание диапазона числовых символов.
     * @author Namespace Stedd
     * @param alphabet используемый алфавит
     * @param firstLetter первая буква
     * @param lastLetter последняя буква
     * @param isCapital показатель принадлежности буквы к заглавной
     * @return диапазон символов
     */
    public static CharRange of(Alphabet alphabet, Letter firstLetter, Letter lastLetter, boolean isCapital) {
        return new CharRange(alphabet, firstLetter, lastLetter, isCapital);
    }

    /**
     * Проверка диапазона числовых символов.
     * @author Namespace Stedd
     * @param a минимальная цифра
     * @param b максимальная цифра
     */
    private void digitCharsChecking(int a, int b) {
        int min = Math.min(a, b),
                max = Math.max(a, b);

        // Если оба числа не укладываются в максимальную цифру
        if (min > 9) {
            super.min = '9';
            super.max = '9';
            return;
        }

        // Если оба числа не укладываются в минимальную цифру
        if (max < 0) {
            super.min = '0';
            super.max = '0';
            return;
        }

        // Если минимальное число не укладывается в минимальную цифру
        super.min = min < 0 ?
                '0' :
                (char) (min + '0');

        // Если максимальное число не укладывается в максимальную цифру
        super.max = max > 9 ?
                '9' :
                (char) (max + '0');
    }

    /**
     * Проверка диапазона буквенных символов.
     * @author Namespace Stedd
     * @param alphabet используемый алфавит
     * @param firstLetter первая буква
     * @param lastLetter последняя буква
     * @param isCapital показатель принадлежности буквы к заглавной
     */
    private void letterCharsChecking(Alphabet alphabet, Letter firstLetter, Letter lastLetter, boolean isCapital) {
        if (firstLetter.ordinal() > lastLetter.ordinal()) {
            Letter spinOffLetter = firstLetter;
            firstLetter = lastLetter;
            lastLetter = spinOffLetter;
        }
        super.min = isCapital ?
                firstLetter.getCapitalLetter() :
                firstLetter.getSmallLetter();
        super.max = isCapital ?
                lastLetter.getCapitalLetter() :
                lastLetter.getSmallLetter();
        for (int i = firstLetter.ordinal();
             alphabet != null && i <= lastLetter.ordinal() && i < alphabet.getLetters().length;
             i++) {
            Letter alphabetLetter = alphabet.getLetters()[i];
            char letter = isCapital ? alphabetLetter.getCapitalLetter() : alphabetLetter.getSmallLetter();
            if (!this.isInRange(letter)) {
                this.extendedAlphabet.add(letter);
            }
        }
    }

    /**
     * Получение расширенного алфавита.
     * @author Namespace Stedd
     * @return расширенный алфавит
     */
    public Character[] getExtendedAlphabet() {
        return Converter.toArray(this.extendedAlphabet, Character.class);
    }

    /**
     * Проверка нахождения символа в пределах заданного диапазона.
     * @author Namespace Stedd
     * @param charee проверяемый символ
     * @return нахождение символа в пределах диапазона
     */
    @Override
    public boolean isInRange(Character charee) {
        return charee != null && (this.min <= charee && charee <= this.max || this.extendedAlphabet.contains(charee));
    }

    /**
     * Проверка нахождения числа в пределах заданного диапазона.
     * @author Namespace Stedd
     * @param number проверяемое число
     * @param min минимальное значение
     * @param max максимальное значение
     * @return нахождение числа в пределах диапазона
     */
    public static boolean isInRange(int number, int min, int max) {
        return min <= number && number <= max;
    }

    /**
     * Получение длины ограниченного диапазона.
     * @author Namespace Stedd
     * @return длина ограниченного диапазона
     */
    @Override
    public BigInteger bigLength() {
        long max = this.max(),
                min = this.min(),
                addition = (max < min ? 0 : 1) + this.extendedAlphabet.size();
        return BigInteger.valueOf(max)
                .subtract(BigInteger.valueOf(min))
                .add(BigInteger.valueOf(addition));
    }

    /**
     * Получение типизированной длины ограниченного диапазона.
     * @author Namespace Stedd
     * @return типизированная длина ограниченного диапазона
     */
    @Override
    public Character tLength() {
        return (char) this.bigLength().longValue();
    }

    /**
     * Получение типизированного минимального значения.
     * @author Namespace Stedd
     * @return типизированное минимальное значение
     */
    @Override
    public Character tMin() {
        return Character.MIN_VALUE;
    }

    /**
     * Получение типизированного максимального значения.
     * @author Namespace Stedd
     * @return типизированное максимальное значение
     */
    @Override
    public Character tMax() {
        return Character.MAX_VALUE;
    }

    /**
     * Получение необходимости смены порядка чисел местами.
     * @author Namespace Stedd
     * @param min минимальное значение
     * @param max максимальное значение
     * @return необходимость смены порядка чисел местами
     */
    @Override
    public boolean isSwapNecessary(Character min, Character max) {
        return min != null && max != null && max < min;
    }

    /**
     * Декрементирование значения.
     * @author Namespace Stedd
     * @param value уменьшаемое значение
     * @return декрементированное значение
     */
    @Override
    public Character decrement(Character value) {
        return (value != null ? (char) (value - this.decrementStep()) : null);
    }

    /**
     * Получение шага декрементирования.
     * @author Namespace Stedd
     * @return шаг декрементирования
     */
    @Override
    public Character decrementStep() {
        return 1;
    }

    /**
     * Инкрементирование значения.
     * @author Namespace Stedd
     * @param value увеличиваемое значение
     * @return инкрементированное значение
     */
    @Override
    public Character increment(Character value) {
        return value != null ? (char) (value + this.incrementStep()) : null;
    }

    /**
     * Получение шага инкрементирования.
     * @author Namespace Stedd
     * @return шаг инкрементирования
     */
    @Override
    public Character incrementStep() {
        return 1;
    }

    /**
     * Преобразование диапазона символов в строку.
     * @author Namespace Stedd
     * @return строчный диапазон символов
     */
    @Override
    public String toString() {
//        return this.firstChar + "-" + this.lastChar;
        return this.min + "-" + this.max;
    }

}
