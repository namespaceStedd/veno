package namespace.stedd.data.type;

import namespace.stedd.data.Converter;
import namespace.stedd.data.adapter.TypeConverterRule;
import namespace.stedd.data.regex.CharRange;
import namespace.stedd.data.type.number.*;
import namespace.stedd.data.type.number.Math;

import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static namespace.stedd.data.type.ExoNumber.random;

/**
 * Расширенное представление коллекций.
 * @author Namespace Stedd
 */
public class ExoCollection {

    /**
     * Оборачивание массива примитивного логического типа.
     * @author Namespace Stedd
     * @param array массив примитивного логического типа
     * @return обёрнутый массив
     */
    public static Boolean[] wrap(boolean[] array) {
        Boolean[] booleans = new Boolean[array.length];
        for (int i = 0; i < booleans.length; i++) {
            booleans[i] = array[i];
        }
        return booleans;
    }

    /**
     * Оборачивание массива примитивных символов.
     * @author Namespace Stedd
     * @param array массив примитивных символов
     * @return обёрнутый массив
     */
    public static Character[] wrap(char[] array) {
        Character[] chars = new Character[array.length];
        for (int i = 0; i < chars.length; i++) {
            chars[i] = array[i];
        }
        return chars;
    }

    /**
     * Оборачивание массива примитивных больших целых чисел.
     * @author Namespace Stedd
     * @param array массив примитивных больших целых чисел
     * @return обёрнутый массив
     */
    public static Long[] wrap(long[] array) {
        Long[] longs = new Long[array.length];
        for (int i = 0; i < longs.length; i++) {
            longs[i] = array[i];
        }
        return longs;
    }

    /**
     * Оборачивание массива примитивных целых чисел.
     * @author Namespace Stedd
     * @param array массив примитивных целых чисел
     * @return обёрнутый массив
     */
    public static Integer[] wrap(int[] array) {
        Integer[] ints = new Integer[array.length];
        for (int i = 0; i < ints.length; i++) {
            ints[i] = array[i];
        }
        return ints;
    }

    /**
     * Оборачивание массива примитивных малых целых чисел.
     * @author Namespace Stedd
     * @param array массив примитивных малых целых чисел
     * @return обёрнутый массив
     */
    public static Short[] wrap(short[] array) {
        Short[] shorts = new Short[array.length];
        for (int i = 0; i < shorts.length; i++) {
            shorts[i] = array[i];
        }
        return shorts;
    }

    /**
     * Оборачивание массива примитивных байт.
     * @author Namespace Stedd
     * @param array массив примитивных байт
     * @return обёрнутый массив
     */
    public static Byte[] wrap(byte[] array) {
        Byte[] bytes = new Byte[array.length];
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = array[i];
        }
        return bytes;
    }

    /**
     * Оборачивание массива примитивных дробных чисел двойной точности.
     * @author Namespace Stedd
     * @param array массив примитивных дробных чисел двойной точности
     * @return обёрнутый массив
     */
    public static Double[] wrap(double[] array) {
        Double[] doubles = new Double[array.length];
        for (int i = 0; i < doubles.length; i++) {
            doubles[i] = array[i];
        }
        return doubles;
    }

    /**
     * Оборачивание массива примитивных дробных чисел.
     * @author Namespace Stedd
     * @param array массив примитивных дробных чисел
     * @return обёрнутый массив
     */
    public static Float[] wrap(float[] array) {
        Float[] floats = new Float[array.length];
        for (int i = 0; i < floats.length; i++) {
            floats[i] = array[i];
        }
        return floats;
    }

    /**
     * Преобразование массива элементов одного типа в массив элементов другого типа.
     * @author Namespace Stedd
     * @param sourceArray массив элементов первого типа
     * @param e2 класс элементов конечного массива
     * @param rule правило конвертирования одного типа в другой
     * @return массив элементов второго типа
     * @param <E1> тип элементов исходного массива
     * @param <E2> тип элементов конечного массива
     */
    public static <E1, E2> E2[] convert(E1[] sourceArray, Class<E2> e2, TypeConverterRule<E1, E2> rule) {
        // noinspection unchecked
        E2[] newArray = (E2[]) Array.newInstance(e2, sourceArray.length);
        for (int i = 0; i < newArray.length; i++) {
            newArray[i] = rule.convert(sourceArray[i]);
        }
        return newArray;
    }

    /**
     * Разворачивание массива обёрнутых примитивных логических типов данных.
     * @author Namespace Stedd
     * @param array массив обёрнутых примитивных логических типов данных
     * @return примитивный массив
     */
    public static boolean[] unwrap(Boolean[] array) {
        boolean[] bools = new boolean[array.length];
        for (int i = 0; i < bools.length; i++) {
            bools[i] = ExoBoolean.parseBoolean(array[i], false);
        }
        return bools;
    }

    /**
     * Разворачивание массива обёрнутых примитивных символов.
     * @author Namespace Stedd
     * @param array массив обёрнутых примитивных символов
     * @return примитивный массив
     */
    public static char[] unwrap(Character[] array) {
        char[] chars = new char[array.length];
        for (int i = 0; i < chars.length; i++) {
            chars[i] = ExoString.parseChar(array[i], (char) 0);
        }
        return chars;
    }

    /**
     * Разворачивание массива обёрнутых примитивных байт.
     * @author Namespace Stedd
     * @param array массив обёрнутых примитивных байт
     * @return примитивный массив
     */
    public static byte[] unwrap(Byte[] array) {
        byte[] bytes = new byte[array.length];
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = ExoByte.parseByte(array[i], (byte) 0x00);
        }
        return bytes;
    }

    /**
     * Разворачивание массива обёрнутых примитивных малых целых чисел.
     * @author Namespace Stedd
     * @param array массив обёрнутых примитивных малых целых чисел
     * @return примитивный массив
     */
    public static short[] unwrap(Short[] array) {
        short[] shorts = new short[array.length];
        for (int i = 0; i < shorts.length; i++) {
            shorts[i] = ExoNumber.parseShort(array[i], (short) 0);
        }
        return shorts;
    }

    /**
     * Разворачивание массива обёрнутых примитивных целых чисел.
     * @author Namespace Stedd
     * @param array массив обёрнутых примитивных целых чисел
     * @return примитивный массив
     */
    public static int[] unwrap(Integer[] array) {
        int[] ints = new int[array.length];
        for (int i = 0; i < ints.length; i++) {
            ints[i] = ExoNumber.parseInteger(array[i], 0);
        }
        return ints;
    }

    /**
     * Разворачивание массива обёрнутых примитивных больших целых чисел.
     * @author Namespace Stedd
     * @param array массив обёрнутых примитивных больших целых чисел
     * @return примитивный массив
     */
    public static long[] unwrap(Long[] array) {
        long[] longs = new long[array.length];
        for (int i = 0; i < longs.length; i++) {
            longs[i] = ExoNumber.parseLong(array[i], 0L);
        }
        return longs;
    }

    /**
     * Разворачивание массива обёрнутых примитивных дробных чисел.
     * @author Namespace Stedd
     * @param array массив обёрнутых примитивных дробных чисел
     * @return примитивный массив
     */
    public static float[] unwrap(Float[] array) {
        float[] floats = new float[array.length];
        for (int i = 0; i < floats.length; i++) {
            floats[i] = (float) ExoNumber.parseNumber(array[i], 0.f);
        }
        return floats;
    }

    /**
     * Разворачивание массива обёрнутых примитивных дробных чисел двойной точности.
     * @author Namespace Stedd
     * @param array массив обёрнутых примитивных дробных чисел двойной точности
     * @return примитивный массив
     */
    public static double[] unwrap(Double[] array) {
        double[] doubles = new double[array.length];
        for (int i = 0; i < doubles.length; i++) {
            doubles[i] = ExoNumber.parseNumber(array[i], 0.);
        }
        return doubles;
    }

    /**
     * Проверка массива на заполненность.
     * @author Namespace Stedd
     * @param array массив
     * @return показатель заполненности списка
     * @param <T> универсальный параметр типа
     */
    @SafeVarargs
    public static <T> boolean isNotNull(T... array) {
        return array != null && array.length > 0;
    }

    /**
     * Преобразование списка в массив.
     * @author Namespace Stedd
     * @param list список объектов
     * @param t класс выходного объекта
     * @return массив
     * @param <T> универсальный параметр типа
     */
    public static <T> T[] toArray(List<T> list, Class<T> t) {
        // noinspection unchecked
        T[] array = (T[]) Array.newInstance(t, list.size());
        for (int i = 0; i < array.length; i++) {
            array[i] = list.get(i);
        }
        return array;
    }

    /**
     * Преобразование массива байт в массив малых целых чисел.
     * @author Namespace Stedd
     * @param array массив байт
     * @return массив малых целых чисел
     */
    public static short[] toShortArray(byte... array) {
        short[] shorts = new short[array.length];
        for (int i = 0; i < shorts.length; i++) {
            shorts[i] = array[i];
        }
        return shorts;
    }

    /**
     * Преобразование массива байт в массив целых чисел.
     * @author Namespace Stedd
     * @param array массив байт
     * @return массив целых чисел
     */
    public static int[] toIntegerArray(byte... array) {
        int[] ints = new int[array.length];
        for (int i = 0; i < ints.length; i++) {
            ints[i] = array[i];
        }
        return ints;
    }

    /**
     * Преобразование массива малых целых чисел в массив целых чисел.
     * @author Namespace Stedd
     * @param array массив малых целых чисел
     * @return массив целых чисел
     */
    public static int[] toIntegerArray(short... array) {
        int[] ints = new int[array.length];
        for (int i = 0; i < ints.length; i++) {
            ints[i] = array[i];
        }
        return ints;
    }

    /**
     * Преобразование массива байт в массив больших целых чисел.
     * @author Namespace Stedd
     * @param array массив байт
     * @return массив больших целых чисел
     */
    public static long[] toLongArray(byte... array) {
        long[] longs = new long[array.length];
        for (int i = 0; i < longs.length; i++) {
            longs[i] = array[i];
        }
        return longs;
    }

    /**
     * Преобразование массива малых целых чисел в массив больших целых чисел.
     * @author Namespace Stedd
     * @param array массив малых целых чисел
     * @return массив больших целых чисел
     */
    public static long[] toLongArray(short... array) {
        long[] longs = new long[array.length];
        for (int i = 0; i < longs.length; i++) {
            longs[i] = array[i];
        }
        return longs;
    }

    /**
     * Преобразование массива целых чисел в массив больших целых чисел.
     * @author Namespace Stedd
     * @param array массив целых чисел
     * @return массив больших целых чисел
     */
    public static long[] toLongArray(int... array) {
        long[] longs = new long[array.length];
        for (int i = 0; i < longs.length; i++) {
            longs[i] = array[i];
        }
        return longs;
    }

    /**
     * Преобразование массива байт в массив дробных чисел двойной точности.
     * @author Namespace Stedd
     * @param array массив байт
     * @return массив дробных чисел двойной точности
     */
    public static double[] toDoubleArray(byte... array) {
        double[] doubles = new double[array.length];
        for (int i = 0; i < doubles.length; i++) {
            doubles[i] = array[i];
        }
        return doubles;
    }

    /**
     * Преобразование массива малых целых чисел в массив дробных чисел двойной точности.
     * @author Namespace Stedd
     * @param array массив малых целых чисел
     * @return массив дробных чисел двойной точности
     */
    public static double[] toDoubleArray(short... array) {
        double[] doubles = new double[array.length];
        for (int i = 0; i < doubles.length; i++) {
            doubles[i] = array[i];
        }
        return doubles;
    }

    /**
     * Преобразование массива целых чисел в массив дробных чисел двойной точности.
     * @author Namespace Stedd
     * @param array массив целых чисел
     * @return массив дробных чисел двойной точности
     */
    public static double[] toDoubleArray(int... array) {
        double[] doubles = new double[array.length];
        for (int i = 0; i < doubles.length; i++) {
            doubles[i] = array[i];
        }
        return doubles;
    }

    /**
     * Преобразование массива больших целых чисел в массив дробных чисел двойной точности.
     * @author Namespace Stedd
     * @param array массив больших целых чисел
     * @return массив дробных чисел двойной точности
     */
    public static double[] toDoubleArray(long... array) {
        double[] doubles = new double[array.length];
        for (int i = 0; i < doubles.length; i++) {
            doubles[i] = array[i];
        }
        return doubles;
    }

    /**
     * Преобразование массива дробных чисел в массив дробных чисел двойной точности.
     * @author Namespace Stedd
     * @param array массив дробных чисел
     * @return массив дробных чисел двойной точности
     */
    public static double[] toDoubleArray(float... array) {
        double[] doubles = new double[array.length];
        for (int i = 0; i < doubles.length; i++) {
            doubles[i] = array[i];
        }
        return doubles;
    }

    /**
     * Преобразование массива в строку с разделителем.
     * @author Namespace Stedd
     * @param array массив
     * @param delimiter разделитель
     * @return строчный массив
     * @param <T> универсальный параметр типа
     */
    public static <T> String toArrayString(T[] array, String delimiter) {
        return ExoString.toArrayString(array, delimiter);
    }

    /**
     * Преобразование массива логического типа данных в строку с разделителем.
     * @author Namespace Stedd
     * @param array массив логического типа данных
     * @param delimiter разделитель
     * @return строчный массив
     */
    public static String toArrayString(boolean[] array, String delimiter) {
        Boolean[] booleans = wrap(array);
        return ExoString.toArrayString(booleans, delimiter);
    }

    /**
     * Преобразование массива символов в строку с разделителем.
     * @author Namespace Stedd
     * @param array массив символов
     * @param delimiter разделитель
     * @return строчный массив
     */
    public static String toArrayString(char[] array, String delimiter) {
        Character[] chars = wrap(array);
        return ExoString.toArrayString(chars, delimiter);
    }

    /**
     * Преобразование массива больших целых чисел в строку с разделителем.
     * @author Namespace Stedd
     * @param array массив больших целых чисел
     * @param delimiter разделитель
     * @return строчный массив
     */
    public static String toArrayString(long[] array, String delimiter) {
        Long[] longs = wrap(array);
        return ExoString.toArrayString(longs, delimiter);
    }

    /**
     * Преобразование массива целых чисел в строку с разделителем.
     * @author Namespace Stedd
     * @param array массив целых чисел
     * @param delimiter разделитель
     * @return строчный массив
     */
    public static String toArrayString(int[] array, String delimiter) {
        Integer[] ints = wrap(array);
        return ExoString.toArrayString(ints, delimiter);
    }

    /**
     * Преобразование массива малых целых чисел в строку с разделителем.
     * @author Namespace Stedd
     * @param array массив малых целых чисел
     * @param delimiter разделитель
     * @return строчный массив
     */
    public static String toArrayString(short[] array, String delimiter) {
        Short[] shorts = wrap(array);
        return ExoString.toArrayString(shorts, delimiter);
    }

    /**
     * Преобразование массива байт в строку с разделителем.
     * @author Namespace Stedd
     * @param array массив байт
     * @param delimiter разделитель
     * @return строчный массив
     */
    public static String toArrayString(byte[] array, String delimiter) {
        Byte[] bytes = wrap(array);
        return ExoString.toArrayString(bytes, delimiter);
    }

    /**
     * Преобразование массива дробных чисел двойной точности в строку с разделителем.
     * @author Namespace Stedd
     * @param array массив дробных чисел двойной точности
     * @param delimiter разделитель
     * @return строчный массив
     */
    public static String toArrayString(double[] array, String delimiter) {
        Double[] doubles = wrap(array);
        return ExoString.toArrayString(doubles, delimiter);
    }

    /**
     * Преобразование массива дробных чисел в строку с разделителем.
     * @author Namespace Stedd
     * @param array массив дробных чисел
     * @param delimiter разделитель
     * @return строчный массив
     */
    public static String toArrayString(float[] array, String delimiter) {
        Float[] floats = wrap(array);
        return ExoString.toArrayString(floats, delimiter);
    }

    /**
     * Преобразование списка элементов одного типа в список элементов другого типа.
     * @author Namespace Stedd
     * @param sourceList список элементов первого типа
     * @param rule правило конвертирования одного типа в другой
     * @return список элементов второго типа
     * @param <E1> тип элементов исходного списка
     * @param <E2> тип элементов конечного списка
     */
    public static <E1, E2> List<E2> convert(List<E1> sourceList, TypeConverterRule<E1, E2> rule) {
        List<E2> newList = new ArrayList<>();
        for (E1 e1 : sourceList) {
            newList.add(rule.convert(e1));
        }
        return newList;
    }

    /**
     * Объединение логического типа данных с массивом.
     * @author Namespace Stedd
     * @param bool логический тип данных
     * @param array массив логического типа данных
     * @return объединённый массив логического типа данных
     */
    public static boolean[] mergeArrays(boolean bool, boolean... array) {
        return ExoCollection.mergeArrays(new boolean[]{bool}, array);
    }

    /**
     * Объединение массивов логического типа данных в один.
     * @author Namespace Stedd
     * @param firstArray первый массив логического типа данных
     * @param secondArray второй массив логического типа данных
     * @return объединённый массив логического типа данных
     */
    public static boolean[] mergeArrays(boolean[] firstArray, boolean secondArray) {
        boolean[] superArray = new boolean[firstArray.length + 1];
        System.arraycopy(firstArray, 0, superArray, 0, firstArray.length);
        superArray[superArray.length - 1] = secondArray;
        return superArray;
    }

    /**
     * Объединение массивов логического типа данных в один.
     * @author Namespace Stedd
     * @param arrays массивы логического типа данных
     * @return объединённый массив логического типа данных
     */
    public static boolean[] mergeArrays(boolean[]... arrays) {
        int superLength = 0;
        for (boolean[] array: arrays) {
            if (array != null) {
                superLength += array.length;
            }
        }
        boolean[] superArray = new boolean[superLength];
        for (int i = 0, index = 0; i < arrays.length; i++) {
            boolean[] array = arrays[i];
            if (array == null) {
                continue;
            }
            System.arraycopy(array, 0, superArray, index, array.length);
            index += array.length;
        }
        return superArray;
    }

    /**
     * Объединение символа с массивом.
     * @author Namespace Stedd
     * @param charee символ
     * @param array массив символов
     * @return объединённый массив символов
     */
    public static char[] mergeArrays(char charee, char... array) {
        return ExoCollection.mergeArrays(new char[]{charee}, array);
    }

    /**
     * Объединение массивов символов в один.
     * @author Namespace Stedd
     * @param firstArray первый массив символов
     * @param secondArray второй массив символов
     * @return объединённый массив символов
     */
    public static char[] mergeArrays(char[] firstArray, char secondArray) {
        char[] superArray = new char[firstArray.length + 1];
        System.arraycopy(firstArray, 0, superArray, 0, firstArray.length);
        superArray[superArray.length - 1] = secondArray;
        return superArray;
    }

    /**
     * Объединение массивов символов в один.
     * @author Namespace Stedd
     * @param arrays массивы символов
     * @return объединённый массив символов
     */
    public static char[] mergeArrays(char[]... arrays) {
        int superLength = 0;
        for (char[] array: arrays) {
            if (array != null) {
                superLength += array.length;
            }
        }
        char[] superArray = new char[superLength];
        for (int i = 0, index = 0; i < arrays.length; i++) {
            char[] array = arrays[i];
            if (array == null) {
                continue;
            }
            System.arraycopy(array, 0, superArray, index, array.length);
            index += array.length;
        }
        return superArray;
    }

    /**
     * Объединение байта с массивом.
     * @author Namespace Stedd
     * @param bytee байт
     * @param array массив байт
     * @return объединённый массив байт
     */
    public static byte[] mergeArrays(byte bytee, byte... array) {
        return ExoCollection.mergeArrays(new byte[]{bytee}, array);
    }

    /**
     * Объединение массивов байт в один.
     * @author Namespace Stedd
     * @param firstArray первый массив байт
     * @param secondArray второй массив байт
     * @return объединённый массив байт
     */
    public static byte[] mergeArrays(byte[] firstArray, byte secondArray) {
        byte[] superArray = new byte[firstArray.length + 1];
        System.arraycopy(firstArray, 0, superArray, 0, firstArray.length);
        superArray[superArray.length - 1] = secondArray;
        return superArray;
    }

    /**
     * Объединение массивов байт в один.
     * @author Namespace Stedd
     * @param arrays массивы байт
     * @return объединённый массив байт
     */
    public static byte[] mergeArrays(byte[]... arrays) {
        int superLength = 0;
        for (byte[] array: arrays) {
            if (array != null) {
                superLength += array.length;
            }
        }
        byte[] superArray = new byte[superLength];
        for (int i = 0, index = 0; i < arrays.length; i++) {
            byte[] array = arrays[i];
            if (array == null) {
                continue;
            }
            System.arraycopy(array, 0, superArray, index, array.length);
            index += array.length;
        }
        return superArray;
    }

    /**
     * Объединение малого целого числа с массивом.
     * @author Namespace Stedd
     * @param number малое целое число
     * @param array массив малых целых чисел
     * @return объединённый массив малых целых чисел
     */
    public static short[] mergeArrays(short number, short... array) {
        return ExoCollection.mergeArrays(new short[]{number}, array);
    }

    /**
     * Объединение массивов малых целых чисел в один.
     * @author Namespace Stedd
     * @param firstArray первый массив малых целых чисел
     * @param secondArray второй массив малых целых чисел
     * @return объединённый массив малых целых чисел
     */
    public static short[] mergeArrays(short[] firstArray, short secondArray) {
        short[] superArray = new short[firstArray.length + 1];
        System.arraycopy(firstArray, 0, superArray, 0, firstArray.length);
        superArray[superArray.length - 1] = secondArray;
        return superArray;
    }

    /**
     * Объединение массивов малых целых чисел в один.
     * @author Namespace Stedd
     * @param arrays массивы малых целых чисел
     * @return объединённый массив малых целых чисел
     */
    public static short[] mergeArrays(short[]... arrays) {
        int superLength = 0;
        for (short[] array: arrays) {
            if (array != null) {
                superLength += array.length;
            }
        }
        short[] superArray = new short[superLength];
        for (int i = 0, index = 0; i < arrays.length; i++) {
            short[] array = arrays[i];
            if (array == null) {
                continue;
            }
            System.arraycopy(array, 0, superArray, index, array.length);
            index += array.length;
        }
        return superArray;
    }

    /**
     * Объединение целого числа с массивом.
     * @author Namespace Stedd
     * @param number целое число
     * @param array массив целых чисел
     * @return объединённый массив целых чисел
     */
    public static int[] mergeArrays(int number, int... array) {
        return ExoCollection.mergeArrays(new int[]{number}, array);
    }

    /**
     * Объединение массивов целых чисел в один.
     * @author Namespace Stedd
     * @param firstArray первый массив целых чисел
     * @param secondArray второй массив целых чисел
     * @return объединённый массив целых чисел
     */
    public static int[] mergeArrays(int[] firstArray, int secondArray) {
        int[] superArray = new int[firstArray.length + 1];
        System.arraycopy(firstArray, 0, superArray, 0, firstArray.length);
        superArray[superArray.length - 1] = secondArray;
        return superArray;
    }

    /**
     * Объединение массивов целых чисел в один.
     * @author Namespace Stedd
     * @param arrays массивы целых чисел
     * @return объединённый массив целых чисел
     */
    public static int[] mergeArrays(int[]... arrays) {
        int superLength = 0;
        for (int[] array: arrays) {
            if (array != null) {
                superLength += array.length;
            }
        }
        int[] superArray = new int[superLength];
        for (int i = 0, index = 0; i < arrays.length; i++) {
            int[] array = arrays[i];
            if (array == null) {
                continue;
            }
            System.arraycopy(array, 0, superArray, index, array.length);
            index += array.length;
        }
        return superArray;
    }

    /**
     * Объединение большого целого числа с массивом.
     * @author Namespace Stedd
     * @param number большое целое число
     * @param array массив больших целых чисел
     * @return объединённый массив больших целых чисел
     */
    public static long[] mergeArrays(long number, long... array) {
        return ExoCollection.mergeArrays(new long[]{number}, array);
    }

    /**
     * Объединение массивов больших целых чисел в один.
     * @author Namespace Stedd
     * @param firstArray первый массив больших целых чисел
     * @param secondArray второй массив больших целых чисел
     * @return объединённый массив больших целых чисел
     */
    public static long[] mergeArrays(long[] firstArray, long secondArray) {
        long[] superArray = new long[firstArray.length + 1];
        System.arraycopy(firstArray, 0, superArray, 0, firstArray.length);
        superArray[superArray.length - 1] = secondArray;
        return superArray;
    }

    /**
     * Объединение массивов больших целых чисел в один.
     * @author Namespace Stedd
     * @param arrays массивы больших целых чисел
     * @return объединённый массив больших целых чисел
     */
    public static long[] mergeArrays(long[]... arrays) {
        int superLength = 0;
        for (long[] array: arrays) {
            if (array != null) {
                superLength += array.length;
            }
        }
        long[] superArray = new long[superLength];
        for (int i = 0, index = 0; i < arrays.length; i++) {
            long[] array = arrays[i];
            if (array == null) {
                continue;
            }
            System.arraycopy(array, 0, superArray, index, array.length);
            index += array.length;
        }
        return superArray;
    }

    /**
     * Объединение дробного числа с массивом.
     * @author Namespace Stedd
     * @param number дробное число
     * @param array массив дробных чисел
     * @return объединённый массив дробных чисел
     */
    public static float[] mergeArrays(float number, float... array) {
        return ExoCollection.mergeArrays(new float[]{number}, array);
    }

    /**
     * Объединение массивов дробных чисел в один.
     * @author Namespace Stedd
     * @param firstArray первый массив дробных чисел
     * @param secondArray второй массив дробных чисел
     * @return объединённый массив дробных чисел
     */
    public static float[] mergeArrays(float[] firstArray, float secondArray) {
        float[] superArray = new float[firstArray.length + 1];
        System.arraycopy(firstArray, 0, superArray, 0, firstArray.length);
        superArray[superArray.length - 1] = secondArray;
        return superArray;
    }

    /**
     * Объединение массивов дробных чисел в один.
     * @author Namespace Stedd
     * @param arrays массивы дробных чисел
     * @return объединённый массив дробных чисел
     */
    public static float[] mergeArrays(float[]... arrays) {
        int superLength = 0;
        for (float[] array: arrays) {
            if (array != null) {
                superLength += array.length;
            }
        }
        float[] superArray = new float[superLength];
        for (int i = 0, index = 0; i < arrays.length; i++) {
            float[] array = arrays[i];
            if (array == null) {
                continue;
            }
            System.arraycopy(array, 0, superArray, index, array.length);
            index += array.length;
        }
        return superArray;
    }

    /**
     * Объединение дробного числа двойной точности с массивом.
     * @author Namespace Stedd
     * @param number дробное число двойной точности
     * @param array массив дробных чисел двойной точности
     * @return объединённый массив дробных чисел двойной точности
     */
    public static double[] mergeArrays(double number, double... array) {
        double[] superArray = new double[array.length + 1];
        superArray[0] = number;
        System.arraycopy(array, 0, superArray, 1, array.length);
        return superArray;
    }

    /**
     * Объединение массивов дробных чисел двойной точности в один.
     * @author Namespace Stedd
     * @param firstArray первый массив дробных чисел двойной точности
     * @param secondArray второй массив дробных чисел двойной точности
     * @return объединённый массив дробных чисел двойной точности
     */
    public static double[] mergeArrays(double[] firstArray, double secondArray) {
        double[] superArray = new double[firstArray.length + 1];
        System.arraycopy(firstArray, 0, superArray, 0, firstArray.length);
        superArray[superArray.length - 1] = secondArray;
        return superArray;
    }

    /**
     * Объединение массивов дробных чисел двойной точности в один.
     * @author Namespace Stedd
     * @param arrays массивы дробных чисел двойной точности
     * @return объединённый массив дробных чисел двойной точности
     */
    public static double[] mergeArrays(double[]... arrays) {
        int superLength = 0;
        for (double[] array: arrays) {
            if (array != null) {
                superLength += array.length;
            }
        }
        double[] superArray = new double[superLength];
        for (int i = 0, index = 0; i < arrays.length; i++) {
            double[] array = arrays[i];
            if (array == null) {
                continue;
            }
            System.arraycopy(array, 0, superArray, index, array.length);
            index += array.length;
        }
        return superArray;
    }

    /**
     * Объединение объекта с массивом.
     * @author Namespace Stedd
     * @param object объект
     * @param array массив объектов
     * @return объединённый массив объектов
     * @param <T> универсальный параметр типа
     */
    @SafeVarargs
    public static <T> T[] mergeArrays(T object, T... array) {
        if (object == null) {
            return array;
        }
        Class<?> tClass = object.getClass();
        // noinspection unchecked
        T[] superArray = (T[]) Array.newInstance(tClass, array.length + 1);
        superArray[0] = object;
        System.arraycopy(array, 0, superArray, 1, array.length);
        return superArray;
    }

    /**
     * Объединение массивов объектов в один.
     * @author Namespace Stedd
     * @param firstArray первый массив объектов
     * @param secondArray второй массив объектов
     * @return объединённый массив объектов
     * @param <T> универсальный параметр типа
     */
    @SafeVarargs
    public static <T> T[] mergeArrays(T[] firstArray, T... secondArray) {
        Class<?> tClass = firstArray.length > 0 ? firstArray[0].getClass() :
                secondArray.length > 0 ? secondArray[0].getClass() :
                        null;
        if (tClass == null) {
            return firstArray;
        }
        // noinspection unchecked
        T[] superArray = (T[]) Array.newInstance(tClass, firstArray.length + secondArray.length);
        System.arraycopy(firstArray, 0, superArray, 0, firstArray.length);
        System.arraycopy(secondArray, 0, superArray, firstArray.length, secondArray.length);
        return superArray;
    }

    /**
     * Объединение массивов в один.
     * @author Namespace Stedd
     * @param firstArray первый массив
     * @param secondArray второй массив
     * @param t класс выходного обхекта
     * @return объединённый массив
     * @param <T> универсальный параметр типа
     */
    public static <T> T[] mergeArrays(T[] firstArray, T[] secondArray, Class<T> t) {
        // noinspection unchecked
        T[] superArray = (T[]) Array.newInstance(t, firstArray.length + secondArray.length);
        System.arraycopy(firstArray, 0, superArray, 0, firstArray.length);
        System.arraycopy(secondArray, 0, superArray, firstArray.length, secondArray.length);
        return superArray;
    }

    /**
     * Объединение массивов объектов в один.
     * @author Namespace Stedd
     * @param arrays массивы объектов
     * @return объединённый массив объектов
     * @param <T> универсальный параметр типа
     */
    @SafeVarargs
    public static <T> T[] mergeArrays(T[]... arrays) {
        Class<?> tClass = null;
        T[] emptyArray = null;
        int superLength = 0;
        for (T[] array : arrays) {
            if (array == null) {
                continue;
            }
            if (array.length > 0) {
                tClass = array[0].getClass();
            }
            emptyArray = array;
            superLength += array.length;
        }
        if (tClass == null) {
            return emptyArray;
        }
        // noinspection unchecked
        T[] superArray = (T[]) Array.newInstance(tClass, superLength);
        for (int i = 0, index = 0; i < arrays.length; i++) {
            T[] array = arrays[i];
            if (array == null) {
                continue;
            }
            System.arraycopy(array, 0, superArray, index, array.length);
            index += array.length;
        }
        return superArray;
    }

    /**
     * Добавление логического типа данных в массив.
     * @author Namespace Stedd
     * @param index индекс добавляемого элемента
     * @param bool логический тип данных
     * @param array массив логического типа данных
     * @return обновлённый массив логического типа данных
     */
    public static boolean[] insert(int index, boolean bool, boolean... array) {
        index = java.lang.Math.clamp(index, 0, array.length);
        if (index == array.length) {
            return ExoCollection.mergeArrays(array, bool);
        }
        boolean[] superArray = new boolean[array.length + 1];
        System.arraycopy(array, 0, superArray, 0, index);
        superArray[index] = bool;
        System.arraycopy(array, index, superArray, index + 1, array.length - index);
        return superArray;
    }

    /**
     * Добавление элементов в исходный массив по индексу.
     * @author Namespace Stedd
     * @param index индекс позиции, на которую добавляются элементы
     * @param sourceArray исходный массив
     * @param appendable добавляемые значения
     * @return обновлённый массив
     */
    public static boolean[] insert(int index, boolean[] sourceArray, boolean... appendable) {
        // Сохранение диапазона исходного массива
        index = java.lang.Math.clamp(index, 0, sourceArray.length);
        // Если индекс равен конечной позиции, то просто объединяем массивы
        if (index == sourceArray.length) {
            return ExoCollection.mergeArrays(sourceArray, appendable);
        }
        // Формирование полного массива
        boolean[] superArray = new boolean[sourceArray.length + appendable.length];
        System.arraycopy(sourceArray, 0, superArray, 0, index);
        System.arraycopy(appendable, 0, superArray, index, appendable.length);
        System.arraycopy(sourceArray, index, superArray, index + appendable.length, sourceArray.length - index);
        return superArray;
    }

    /**
     * Добавление символа в массив.
     * @author Namespace Stedd
     * @param index индекс добавляемого элемента
     * @param charee символ
     * @param array массив символов
     * @return обновлённый массив символов
     */
    public static char[] insert(int index, char charee, char... array) {
        index = java.lang.Math.clamp(index, 0, array.length);
        if (index == array.length) {
            return ExoCollection.mergeArrays(array, charee);
        }
        char[] superArray = new char[array.length + 1];
        System.arraycopy(array, 0, superArray, 0, index);
        superArray[index] = charee;
        System.arraycopy(array, index, superArray, index + 1, array.length - index);
        return superArray;
    }

    /**
     * Добавление элементов в исходный массив по индексу.
     * @author Namespace Stedd
     * @param index индекс позиции, на которую добавляются элементы
     * @param sourceArray исходный массив
     * @param appendable добавляемые значения
     * @return обновлённый массив
     */
    public static char[] insert(int index, char[] sourceArray, char... appendable) {
        // Сохранение диапазона исходного массива
        index = java.lang.Math.clamp(index, 0, sourceArray.length);
        // Если индекс равен конечной позиции, то просто объединяем массивы
        if (index == sourceArray.length) {
            return ExoCollection.mergeArrays(sourceArray, appendable);
        }
        // Формирование полного массива
        char[] superArray = new char[sourceArray.length + appendable.length];
        System.arraycopy(sourceArray, 0, superArray, 0, index);
        System.arraycopy(appendable, 0, superArray, index, appendable.length);
        System.arraycopy(sourceArray, index, superArray, index + appendable.length, sourceArray.length - index);
        return superArray;
    }

    /**
     * Добавление байта в массив.
     * @author Namespace Stedd
     * @param index индекс добавляемого элемента
     * @param bytee байт
     * @param array массив байт
     * @return обновлённый массив байт
     */
    public static byte[] insert(int index, byte bytee, byte... array) {
        index = java.lang.Math.clamp(index, 0, array.length);
        if (index == array.length) {
            return ExoCollection.mergeArrays(array, bytee);
        }
        byte[] superArray = new byte[array.length + 1];
        System.arraycopy(array, 0, superArray, 0, index);
        superArray[index] = bytee;
        System.arraycopy(array, index, superArray, index + 1, array.length - index);
        return superArray;
    }

    /**
     * Добавление малого целого числа в массив.
     * @author Namespace Stedd
     * @param index индекс добавляемого элемента
     * @param number малое целое число
     * @param array массив малых целых чисел
     * @return обновлённый массив малых целых чисел
     */
    public static short[] insert(int index, short number, short... array) {
        index = java.lang.Math.clamp(index, 0, array.length);
        if (index == array.length) {
            return ExoCollection.mergeArrays(array, number);
        }
        short[] superArray = new short[array.length + 1];
        System.arraycopy(array, 0, superArray, 0, index);
        superArray[index] = number;
        System.arraycopy(array, index, superArray, index + 1, array.length - index);
        return superArray;
    }

    /**
     * Добавление элементов в исходный массив по индексу.
     * @author Namespace Stedd
     * @param index индекс позиции, на которую добавляются элементы
     * @param sourceArray исходный массив
     * @param appendable добавляемые значения
     * @return обновлённый массив
     */
    public static byte[] insert(int index, byte[] sourceArray, byte... appendable) {
        // Сохранение диапазона исходного массива
        index = java.lang.Math.clamp(index, 0, sourceArray.length);
        // Если индекс равен конечной позиции, то просто объединяем массивы
        if (index == sourceArray.length) {
            return ExoCollection.mergeArrays(sourceArray, appendable);
        }
        // Формирование полного массива
        byte[] superArray = new byte[sourceArray.length + appendable.length];
        System.arraycopy(sourceArray, 0, superArray, 0, index);
        System.arraycopy(appendable, 0, superArray, index, appendable.length);
        System.arraycopy(sourceArray, index, superArray, index + appendable.length, sourceArray.length - index);
        return superArray;
    }

    /**
     * Добавление элементов в исходный массив по индексу.
     * @author Namespace Stedd
     * @param index индекс позиции, на которую добавляются элементы
     * @param sourceArray исходный массив
     * @param appendable добавляемые значения
     * @return обновлённый массив
     */
    public static short[] insert(int index, short[] sourceArray, short... appendable) {
        // Сохранение диапазона исходного массива
        index = java.lang.Math.clamp(index, 0, sourceArray.length);
        // Если индекс равен конечной позиции, то просто объединяем массивы
        if (index == sourceArray.length) {
            return ExoCollection.mergeArrays(sourceArray, appendable);
        }
        // Формирование полного массива
        short[] superArray = new short[sourceArray.length + appendable.length];
        System.arraycopy(sourceArray, 0, superArray, 0, index);
        System.arraycopy(appendable, 0, superArray, index, appendable.length);
        System.arraycopy(sourceArray, index, superArray, index + appendable.length, sourceArray.length - index);
        return superArray;
    }

    /**
     * Добавление целого числа в массив.
     * @author Namespace Stedd
     * @param index индекс добавляемого элемента
     * @param number целое число
     * @param array массив целых чисел
     * @return обновлённый массив целых чисел
     */
    public static int[] insert(int index, int number, int... array) {
        index = java.lang.Math.clamp(index, 0, array.length);
        if (index == array.length) {
            return ExoCollection.mergeArrays(array, number);
        }
        int[] superArray = new int[array.length + 1];
        System.arraycopy(array, 0, superArray, 0, index);
        superArray[index] = number;
        System.arraycopy(array, index, superArray, index + 1, array.length - index);
        return superArray;
    }

    /**
     * Добавление элементов в исходный массив по индексу.
     * @author Namespace Stedd
     * @param index индекс позиции, на которую добавляются элементы
     * @param sourceArray исходный массив
     * @param appendable добавляемые значения
     * @return обновлённый массив
     */
    public static int[] insert(int index, int[] sourceArray, int... appendable) {
        // Сохранение диапазона исходного массива
        index = java.lang.Math.clamp(index, 0, sourceArray.length);
        // Если индекс равен конечной позиции, то просто объединяем массивы
        if (index == sourceArray.length) {
            return ExoCollection.mergeArrays(sourceArray, appendable);
        }
        // Формирование полного массива
        int[] superArray = new int[sourceArray.length + appendable.length];
        System.arraycopy(sourceArray, 0, superArray, 0, index);
        System.arraycopy(appendable, 0, superArray, index, appendable.length);
        System.arraycopy(sourceArray, index, superArray, index + appendable.length, sourceArray.length - index);
        return superArray;
    }

    /**
     * Добавление большого целого числа в массив.
     * @author Namespace Stedd
     * @param index индекс добавляемого элемента
     * @param number большое целое число
     * @param array массив больших целых чисел
     * @return обновлённый массив больших целых чисел
     */
    public static long[] insert(int index, long number, long... array) {
        index = java.lang.Math.clamp(index, 0, array.length);
        if (index == array.length) {
            return ExoCollection.mergeArrays(array, number);
        }
        long[] superArray = new long[array.length + 1];
        System.arraycopy(array, 0, superArray, 0, index);
        superArray[index] = number;
        System.arraycopy(array, index, superArray, index + 1, array.length - index);
        return superArray;
    }

    /**
     * Добавление элементов в исходный массив по индексу.
     * @author Namespace Stedd
     * @param index индекс позиции, на которую добавляются элементы
     * @param sourceArray исходный массив
     * @param appendable добавляемые значения
     * @return обновлённый массив
     */
    public static long[] insert(int index, long[] sourceArray, long... appendable) {
        // Сохранение диапазона исходного массива
        index = java.lang.Math.clamp(index, 0, sourceArray.length);
        // Если индекс равен конечной позиции, то просто объединяем массивы
        if (index == sourceArray.length) {
            return ExoCollection.mergeArrays(sourceArray, appendable);
        }
        // Формирование полного массива
        long[] superArray = new long[sourceArray.length + appendable.length];
        System.arraycopy(sourceArray, 0, superArray, 0, index);
        System.arraycopy(appendable, 0, superArray, index, appendable.length);
        System.arraycopy(sourceArray, index, superArray, index + appendable.length, sourceArray.length - index);
        return superArray;
    }

    /**
     * Добавление дробного числа в массив.
     * @author Namespace Stedd
     * @param index индекс добавляемого элемента
     * @param number дробное число
     * @param array массив дробных чисел
     * @return обновлённый массив дробных чисел
     */
    public static float[] insert(int index, float number, float... array) {
        index = java.lang.Math.clamp(index, 0, array.length);
        if (index == array.length) {
            return ExoCollection.mergeArrays(array, number);
        }
        float[] superArray = new float[array.length + 1];
        System.arraycopy(array, 0, superArray, 0, index);
        superArray[index] = number;
        System.arraycopy(array, index, superArray, index + 1, array.length - index);
        return superArray;
    }

    /**
     * Добавление элементов в исходный массив по индексу.
     * @author Namespace Stedd
     * @param index индекс позиции, на которую добавляются элементы
     * @param sourceArray исходный массив
     * @param appendable добавляемые значения
     * @return обновлённый массив
     */
    public static float[] insert(int index, float[] sourceArray, float... appendable) {
        // Сохранение диапазона исходного массива
        index = java.lang.Math.clamp(index, 0, sourceArray.length);
        // Если индекс равен конечной позиции, то просто объединяем массивы
        if (index == sourceArray.length) {
            return ExoCollection.mergeArrays(sourceArray, appendable);
        }
        // Формирование полного массива
        float[] superArray = new float[sourceArray.length + appendable.length];
        System.arraycopy(sourceArray, 0, superArray, 0, index);
        System.arraycopy(appendable, 0, superArray, index, appendable.length);
        System.arraycopy(sourceArray, index, superArray, index + appendable.length, sourceArray.length - index);
        return superArray;
    }

    /**
     * Добавление дробного числа двойной точности в массив.
     * @author Namespace Stedd
     * @param index индекс добавляемого элемента
     * @param number дробное число двойной точности
     * @param array массив дробных чисел двойной точности
     * @return обновлённый массив дробных чисел двойной точности
     */
    public static double[] insert(int index, double number, double... array) {
        index = java.lang.Math.clamp(index, 0, array.length);
        if (index == array.length) {
            return ExoCollection.mergeArrays(array, number);
        }
        double[] superArray = new double[array.length + 1];
        System.arraycopy(array, 0, superArray, 0, index);
        superArray[index] = number;
        System.arraycopy(array, index, superArray, index + 1, array.length - index);
        return superArray;
    }

    /**
     * Добавление элементов в исходный массив по индексу.
     * @author Namespace Stedd
     * @param index индекс позиции, на которую добавляются элементы
     * @param sourceArray исходный массив
     * @param appendable добавляемые значения
     * @return обновлённый массив
     */
    public static double[] insert(int index, double[] sourceArray, double... appendable) {
        // Сохранение диапазона исходного массива
        index = java.lang.Math.clamp(index, 0, sourceArray.length);
        // Если индекс равен конечной позиции, то просто объединяем массивы
        if (index == sourceArray.length) {
            return ExoCollection.mergeArrays(sourceArray, appendable);
        }
        // Формирование полного массива
        double[] superArray = new double[sourceArray.length + appendable.length];
        System.arraycopy(sourceArray, 0, superArray, 0, index);
        System.arraycopy(appendable, 0, superArray, index, appendable.length);
        System.arraycopy(sourceArray, index, superArray, index + appendable.length, sourceArray.length - index);
        return superArray;
    }

    /**
     * Добавление элементов в исходный массив по индексу.
     * @author Namespace Stedd
     * @param index индекс позиции, на которую добавляются элементы
     * @param sourceArray исходный массив
     * @param appendable добавляемые значения
     * @return обновлённый массив
     * @param <T> универсальный параметр типа
     */
    @SafeVarargs
    public static <T>  T[] insert(int index, T[] sourceArray, T... appendable) {
        // Получение классов объектов
        Class<?> tSourceClass = sourceArray.length > 0 ? sourceArray[0].getClass() : null;
        Class<?> tAppendableClass = appendable.length > 0 ? appendable[0].getClass() : null;
        // Если ни один класс не был получен, просто возвращается оригинальный массив
        if (tSourceClass == null && tAppendableClass == null) {
            return sourceArray;
        }
        // Если один из классов NULL, возвращаем другой
        if (tSourceClass == null) {
            return appendable;
        }
        if (tAppendableClass == null) {
            return sourceArray;
        }
        // Если оба класса получены, проверяем равенство
        if (!tSourceClass.equals(tAppendableClass)) {
            return sourceArray;
        }
        // Сохранение диапазона исходного массива
        index = java.lang.Math.clamp(index, 0, sourceArray.length);
        // Если индекс равен конечной позиции, то просто объединяем массивы
        if (index == sourceArray.length) {
            return ExoCollection.mergeArrays(sourceArray, appendable);
        }
        // Формирование полного массива в случае, если их классы всё-таки равны
        // noinspection unchecked
        T[] superArray = (T[]) Array.newInstance(tSourceClass, sourceArray.length + appendable.length);
        System.arraycopy(sourceArray, 0, superArray, 0, index);
        System.arraycopy(appendable, 0, superArray, index, appendable.length);
        System.arraycopy(sourceArray, index, superArray, index + appendable.length, sourceArray.length - index);
        return superArray;
    }

    /**
     * Создание массива случайных логических типов данных указанной длины.
     * @author Namespace Stedd
     * @param length длина массива
     * @return массив случайных логических типов данных
     */
    public static boolean[] generateBooleanArray(int length) {
        boolean[] bools = new boolean[length];
        for (int i = 0; i < bools.length; i++) {
            bools[i] = random.nextBoolean();
        }
        return bools;
    }

    /**
     * Создание массива случайных символов указанной длины.
     * @author Namespace Stedd
     * @param length длина массива
     * @return массив случайных символов
     */
    public static char[] generateCharArray(int length) {
        return generateCharArray(Character.MIN_VALUE, Character.MAX_VALUE, length);
    }

    /**
     * Создание массива случайных символов указанной длины.
     * @author Namespace Stedd
     * @param from начальный символ
     * @param to конечный символ
     * @param length длина массива
     * @return массив случайных символов
     */
    public static char[] generateCharArray(int from, int to, int length) {
        return generateCharArray((char) from, (char) to, length, new char[0]);
    }

    /**
     * Создание массива случайных символов указанной длины.
     * @author Namespace Stedd
     * @param from начальный символ
     * @param to конечный символ
     * @param length длина массива
     * @param additionals дополнительные символы
     * @return массив случайных символов
     */
    public static char[] generateCharArray(char from, char to, int length, char... additionals) {
        char[] chars = new char[length];
        if (to == from && additionals.length == 0) {
            Arrays.fill(chars, from);
            return chars;
        }
        else if (to < from && additionals.length == 0) {
            return chars;
        }
        for (int i = 0; i < chars.length; i++) {
            if (to < from) {
                chars[i] = additionals[random.nextInt(additionals.length)];
            }
            else {
                int code = (random.nextInt(to + additionals.length + 1 - from) + from);
                chars[i] = (char) (code > to ? additionals[code - 1 - to] : code);
            }
        }
        return chars;
    }

    /**
     * Создание массива случайных символов указанной длины.
     * @author Namespace Stedd
     * @param range диапазон значений
     * @param length длина массива
     * @return массив случайных символов
     */
    public static char[] generateCharArray(CharRange range, int length) {
        return generateCharArray(range.min(), range.max(), length, unwrap(range.getExtendedAlphabet()));
    }

    /**
     * Создание массива случайных байт указанной длины.
     * @author Namespace Stedd
     * @param length длина массива
     * @return массив случайных чисел
     */
    public static byte[] generateByteArray(int length) {
        return generateByteArray(Byte.MIN_VALUE, Byte.MAX_VALUE, length);
    }

    /**
     * Создание массива случайных байт указанной длины.
     * @author Namespace Stedd
     * @param min минимальное значение
     * @param max максимальное значение
     * @param length длина массива
     * @return массив случайных чисел
     */
    public static byte[] generateByteArray(byte min, byte max, int length) {
        byte[] bytes = new byte[length];
        if (max == min) {
            Arrays.fill(bytes, min);
            return bytes;
        }
        else if (max < min) {
            return bytes;
        }
        if (max < Byte.MAX_VALUE) {
            max++;
        }
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = (byte) random.nextInt(min, max);
        }
        return bytes;
    }

    /**
     * Создание массива случайных байт указанной длины.
     * @author Namespace Stedd
     * @param range диапазон значений
     * @param length длина массива
     * @return массив случайных чисел
     */
    public static byte[] generateByteArray(ByteRange range, int length) {
        return generateByteArray(range.min(), range.max(), length);
    }

    /**
     * Создание массива случайных малых целых чисел указанной длины.
     * @author Namespace Stedd
     * @param length длина массива
     * @return массив случайных чисел
     */
    public static short[] generateShortArray(int length) {
        return generateShortArray(Short.MIN_VALUE, Short.MAX_VALUE, length);
    }

    /**
     * Создание массива случайных малых целых чисел указанной длины.
     * @author Namespace Stedd
     * @param min минимальное значение
     * @param max максимальное значение
     * @param length длина массива
     * @return массив случайных чисел
     */
    public static short[] generateShortArray(short min, short max, int length) {
        short[] shorts = new short[length];
        if (max == min) {
            Arrays.fill(shorts, min);
            return shorts;
        }
        else if (max < min) {
            return shorts;
        }
        if (max < Short.MAX_VALUE) {
            max++;
        }
        for (int i = 0; i < shorts.length; i++) {
            shorts[i] = (short) random.nextInt(min, max);
        }
        return shorts;
    }

    /**
     * Создание массива случайных малых целых чисел указанной длины.
     * @author Namespace Stedd
     * @param range диапазон значений
     * @param length длина массива
     * @return массив случайных чисел
     */
    public static short[] generateShortArray(ShortRange range, int length) {
        return generateShortArray(range.min(), range.max(), length);
    }

    /**
     * Создание массива случайных целых чисел указанной длины.
     * @author Namespace Stedd
     * @param length длина массива
     * @return массив случайных чисел
     */
    public static int[] generateIntegerArray(int length) {
        return generateIntegerArray(Integer.MIN_VALUE, Integer.MAX_VALUE, length);
    }

    /**
     * Создание массива случайных целых чисел указанной длины.
     * @author Namespace Stedd
     * @param min минимальное значение
     * @param max максимальное значение
     * @param length длина массива
     * @return массив случайных чисел
     */
    public static int[] generateIntegerArray(int min, int max, int length) {
        int[] ints = new int[length];
        if (max == min) {
            Arrays.fill(ints, min);
            return ints;
        }
        else if (max < min) {
            return ints;
        }
        if (max < Integer.MAX_VALUE) {
            max++;
        }
        for (int i = 0; i < ints.length; i++) {
            ints[i] = random.nextInt(min, max);
        }
        return ints;
    }

    /**
     * Создание массива случайных целых чисел указанной длины.
     * @author Namespace Stedd
     * @param range диапазон значений
     * @param length длина массива
     * @return массив случайных чисел
     */
    public static int[] generateIntegerArray(IntRange range, int length) {
        return generateIntegerArray(range.min(), range.max(), length);
    }

    /**
     * Создание массива случайных больших целых чисел указанной длины.
     * @author Namespace Stedd
     * @param length длина массива
     * @return массив случайных чисел
     */
    public static long[] generateLongArray(int length) {
        return generateLongArray(Long.MIN_VALUE, Long.MAX_VALUE, length);
    }

    /**
     * Создание массива случайных больших целых чисел указанной длины.
     * @author Namespace Stedd
     * @param min минимальное значение
     * @param max максимальное значение
     * @param length длина массива
     * @return массив случайных чисел
     */
    public static long[] generateLongArray(long min, long max, int length) {
        long[] longs = new long[length];
        if (max == min) {
            Arrays.fill(longs, min);
            return longs;
        }
        else if (max < min) {
            return longs;
        }
        if (max < Long.MAX_VALUE) {
            max++;
        }
        for (int i = 0; i < longs.length; i++) {
            longs[i] = random.nextLong(min, max);
        }
        return longs;
    }

    /**
     * Создание массива случайных больших целых чисел указанной длины.
     * @author Namespace Stedd
     * @param range диапазон значений
     * @param length длина массива
     * @return массив случайных чисел
     */
    public static long[] generateLongArray(LongRange range, int length) {
        return generateLongArray(range.min(), range.max(), length);
    }

    /**
     * Создание массива случайных дробных чисел указанной длины.
     * @author Namespace Stedd
     * @param length длина массива
     * @return массив случайных чисел
     */
    public static float[] generateFloatArray(int length) {
        return generateFloatArray(-Float.MAX_VALUE, Float.MAX_VALUE, length);
    }

    /**
     * Создание массива случайных дробных чисел указанной длины.
     * @author Namespace Stedd
     * @param length длина массива
     * @param accuracy точность округления
     * @return массив случайных чисел
     */
    public static float[] generateFloatArray(int accuracy, int length) {
        return generateFloatArray(-Float.MAX_VALUE, Float.MAX_VALUE, accuracy, length);
    }

    /**
     * Создание массива случайных дробных чисел указанной длины.
     * @author Namespace Stedd
     * @param min минимальное значение
     * @param max максимальное значение
     * @param length длина массива
     * @return массив случайных чисел
     */
    public static float[] generateFloatArray(float min, float max, int length) {
        return generateFloatArray(FloatRange.create(min, max), length);
    }

    /**
     * Создание массива случайных дробных чисел указанной длины.
     * @author Namespace Stedd
     * @param min минимальное значение
     * @param max максимальное значение
     * @param accuracy точность округления
     * @param length длина массива
     * @return массив случайных чисел
     */
    public static float[] generateFloatArray(float min, float max, int accuracy, int length) {
        return generateFloatArray(FloatRange.create(min, max), accuracy, length);
    }

    /**
     * Создание массива случайных дробных чисел указанной длины.
     * @author Namespace Stedd
     * @param range диапазон значений
     * @param length длина массива
     * @return массив случайных чисел
     */
    public static float[] generateFloatArray(FloatRange range, int length) {
        return generateFloatArray(range, -1, length);
    }

    /**
     * Создание массива случайных дробных чисел указанной длины.
     * @author Namespace Stedd
     * @param range диапазон значений
     * @param accuracy точность округления
     * @param length длина массива
     * @return массив случайных чисел
     */
    public static float[] generateFloatArray(FloatRange range, int accuracy, int length) {
        float[] floats = new float[length];
        BigDecimal min = range.bigMin(),
                max = range.bigMax();
        if (max.compareTo(min) == 0) {
            Arrays.fill(floats, max.floatValue());
            return floats;
        }
        if (max.compareTo(min) < 0) {
            return floats;
        }
        if (max.compareTo(BigDecimal.valueOf(Float.MAX_VALUE)) < 0) {
            max = max.add(BigDecimal.valueOf(Float.MIN_VALUE));
        }
        for (int i = 0; i < floats.length; i++) {
            floats[i] = namespace.stedd.data.type.number.Math.round(random.nextFloat(
                    java.lang.Math.clamp(min.floatValue(), -Float.MAX_VALUE, Float.MAX_VALUE),
                    java.lang.Math.clamp(max.floatValue(), -Float.MAX_VALUE, Float.MAX_VALUE)
            ), accuracy);
        }
        return floats;
    }

    /**
     * Создание массива случайных дробных чисел двойной точности указанной длины.
     * @author Namespace Stedd
     * @param length длина массива
     * @return массив случайных чисел
     */
    public static double[] generateDoubleArray(int length) {
        return generateDoubleArray(-Double.MAX_VALUE, Double.MAX_VALUE, length);
    }

    /**
     * Создание массива случайных дробных чисел двойной точности указанной длины.
     * @author Namespace Stedd
     * @param accuracy точность округления
     * @param length длина массива
     * @return массив случайных чисел
     */
    public static double[] generateDoubleArray(int accuracy, int length) {
        return generateDoubleArray(-Double.MAX_VALUE, Double.MAX_VALUE, accuracy, length);
    }

    /**
     * Создание массива случайных дробных чисел двойной точности указанной длины.
     * @author Namespace Stedd
     * @param min минимальное значение
     * @param max максимальное значение
     * @param length длина массива
     * @return массив случайных чисел
     */
    public static double[] generateDoubleArray(double min, double max, int length) {
        return generateDoubleArray(DoubleRange.create(min, max), length);
    }

    /**
     * Создание массива случайных дробных чисел двойной точности указанной длины.
     * @author Namespace Stedd
     * @param min минимальное значение
     * @param max максимальное значение
     * @param accuracy точность округления
     * @param length длина массива
     * @return массив случайных чисел
     */
    public static double[] generateDoubleArray(double min, double max, int accuracy, int length) {
        return generateDoubleArray(DoubleRange.create(min, true, max, true), accuracy, length);
    }

    /**
     * Создание массива случайных дробных чисел двойной точности указанной длины.
     * @author Namespace Stedd
     * @param range диапазон значений
     * @param length длина массива
     * @return массив случайных чисел
     */
    public static double[] generateDoubleArray(DoubleRange range, int length) {
        return generateDoubleArray(range, -1, length);
    }

    /**
     * Создание массива случайных дробных чисел двойной точности указанной длины.
     * @author Namespace Stedd
     * @param range диапазон значений
     * @param accuracy точность округления
     * @param length длина массива
     * @return массив случайных чисел
     */
    public static double[] generateDoubleArray(DoubleRange range, int accuracy, int length) {
        double[] doubles = new double[length];
        BigDecimal min = range.bigMin(),
                max = range.bigMax();
        if (max.compareTo(min) == 0) {
            Arrays.fill(doubles, max.doubleValue());
            return doubles;
        }
        if (max.compareTo(min) < 0) {
            return doubles;
        }
        if (max.compareTo(BigDecimal.valueOf(Double.MAX_VALUE)) < 0) {
            max = max.add(BigDecimal.valueOf(Double.MIN_VALUE));
        }
        for (int i = 0; i < doubles.length; i++) {
            doubles[i] = Math.round(random.nextDouble(min.doubleValue(), max.doubleValue()), accuracy);
        }
        return doubles;
    }

    /**
     * Приведение массива к указанной длине.
     * @author Namespace Stedd
     * @param length длина массива
     * @param array массив данных
     * @return массив данных указанной длины
     */
    public static boolean[] leadToLength(int length, boolean... array) {
        if (array.length < length) {
            return mergeArrays(array, ExoBoolean.repeat(false, length - array.length));
        }
        else if (array.length > length) {
            return Arrays.copyOfRange(array, 0, length);
        }
        else {
            return array;
        }
    }

    /**
     * Приведение массива к указанной длине.
     * @author Namespace Stedd
     * @param length длина массива
     * @param array массив данных
     * @return массив данных указанной длины
     */
    public static char[] leadToLength(int length, char... array) {
        if (array.length < length) {
            return mergeArrays(array, ExoString.repeat(' ', length - array.length));
        }
        else if (array.length > length) {
            return Arrays.copyOfRange(array, 0, length);
        }
        else {
            return array;
        }
    }

    /**
     * Приведение массива к указанной длине.
     * @author Namespace Stedd
     * @param length длина массива
     * @param array массив данных
     * @return массив данных указанной длины
     */
    public static byte[] leadToLength(int length, byte... array) {
        if (array.length < length) {
            return mergeArrays(array, ExoNumber.repeat((byte) 0, length - array.length));
        }
        else if (array.length > length) {
            return Arrays.copyOfRange(array, 0, length);
        }
        else {
            return array;
        }
    }

    /**
     * Приведение массива к указанной длине.
     * @author Namespace Stedd
     * @param length длина массива
     * @param array массив данных
     * @return массив данных указанной длины
     */
    public static short[] leadToLength(int length, short... array) {
        if (array.length < length) {
            return mergeArrays(array, ExoNumber.repeat((short) 0, length - array.length));
        }
        else if (array.length > length) {
            return Arrays.copyOfRange(array, 0, length);
        }
        else {
            return array;
        }
    }

    /**
     * Приведение массива к указанной длине.
     * @author Namespace Stedd
     * @param length длина массива
     * @param array массив данных
     * @return массив данных указанной длины
     */
    public static int[] leadToLength(int length, int... array) {
        if (array.length < length) {
            return mergeArrays(array, ExoNumber.repeat(0, length - array.length));
        }
        else if (array.length > length) {
            return Arrays.copyOfRange(array, 0, length);
        }
        else {
            return array;
        }
    }

    /**
     * Приведение массива к указанной длине.
     * @author Namespace Stedd
     * @param length длина массива
     * @param array массив данных
     * @return массив данных указанной длины
     */
    public static long[] leadToLength(int length, long... array) {
        if (array.length < length) {
            return mergeArrays(array, ExoNumber.repeat(0L, length - array.length));
        }
        else if (array.length > length) {
            return Arrays.copyOfRange(array, 0, length);
        }
        else {
            return array;
        }
    }

    /**
     * Приведение массива к указанной длине.
     * @author Namespace Stedd
     * @param length длина массива
     * @param array массив данных
     * @return массив данных указанной длины
     */
    public static float[] leadToLength(int length, float... array) {
        if (array.length < length) {
            return mergeArrays(array, ExoNumber.repeat(0.f, length - array.length));
        }
        else if (array.length > length) {
            return Arrays.copyOfRange(array, 0, length);
        }
        else {
            return array;
        }
    }

    /**
     * Приведение массива к указанной длине.
     * @author Namespace Stedd
     * @param length длина массива
     * @param array массив данных
     * @return массив данных указанной длины
     */
    public static double[] leadToLength(int length, double... array) {
        if (array.length < length) {
            return mergeArrays(array, ExoNumber.repeat(0., length - array.length));
        }
        else if (array.length > length) {
            return Arrays.copyOfRange(array, 0, length);
        }
        else {
            return array;
        }
    }

    /**
     * Приведение массива к указанной длине.
     * @author Namespace Stedd
     * @param length длина массива
     * @param defaultValue значение по умолчанию
     * @param array массив данных
     * @return массив данных указанной длины
     * @param <T> универсальный параметр типа
     */
    @SafeVarargs
    public static <T> T[] leadToLength(int length, T defaultValue, T... array) {
        if (array.length < length) {
            return mergeArrays(array, repeat(defaultValue, length - array.length));
        }
        else if (array.length > length) {
            return Arrays.copyOfRange(array, 0, length);
        }
        else {
            return array;
        }
    }

    /**
     * Повторение объекта указанное количество раз.
     * @author Namespace Stedd
     * @param t повторяемый объект
     * @param times количество повторений
     * @return массив объектов повторённых значений
     * @param <T> универсальный параметр типа
     */
    public static <T> T[] repeat(T t, int times) {
        times = java.lang.Math.clamp(times, 0, Integer.MAX_VALUE);
        // noinspection unchecked
        T[] data = (T[]) (Array.newInstance(t.getClass(), times));
        for (int i = 0; i < times; i++) {
            data[i] = t;
        }
        return data;
    }

    /**
     * Проверка списка на заполненность.
     * @author Namespace Stedd
     * @param list список
     * @return показатель заполненности списка
     * @param <T> универсальный параметр типа
     */
    public static <T> boolean isNotNull(List<T> list) {
        return list != null && !list.isEmpty();
    }

    /**
     * Преобразование массива в список.
     * @author Namespace Stedd
     * @param array массив
     * @return список
     * @param <T> универсальный параметр типа
     */
    @SafeVarargs
    public static <T> List<T> toList(T... array) {
        List<T> list = (List<T>) new ArrayList<T>();
        list.addAll(Arrays.asList(array));
        return list;
    }

    /**
     * Преобразование массива логического типа данных в список.
     * @author Namespace Stedd
     * @param array массив логического типа данных
     * @return список
     */
    public static List<Boolean> toList(boolean... array) {
        Boolean[] booleans = wrap(array);
        return toList(booleans);
    }

    /**
     * Преобразование массива символов в список.
     * @author Namespace Stedd
     * @param array массив символов
     * @return список
     */
    public static List<Character> toList(char... array) {
        Character[] chars = wrap(array);
        return toList(chars);
    }

    /**
     * Преобразование массива больших целых чисел в список.
     * @author Namespace Stedd
     * @param array массив больших целых чисел
     * @return список
     */
    public static List<Long> toList(long... array) {
        Long[] longs = wrap(array);
        return toList(longs);
    }

    /**
     * Преобразование массива целых чисел в список.
     * @author Namespace Stedd
     * @param array массив целых чисел
     * @return список
     */
    public static List<Integer> toList(int... array) {
        Integer[] ints = wrap(array);
        return toList(ints);
    }

    /**
     * Преобразование массива малых целых чисел в список.
     * @author Namespace Stedd
     * @param array массив малых целых чисел
     * @return список
     */
    public static List<Short> toList(short... array) {
        Short[] shorts = wrap(array);
        return toList(shorts);
    }

    /**
     * Преобразование массива байт в список.
     * @author Namespace Stedd
     * @param array массив байт
     * @return список
     */
    public static List<Byte> toList(byte... array) {
        Byte[] bytes = wrap(array);
        return toList(bytes);
    }

    /**
     * Преобразование массива дробных чисел двойной точности в список.
     * @author Namespace Stedd
     * @param array массив дробных чисел двойной точности
     * @return список
     */
    public static List<Double> toList(double... array) {
        Double[] doubles = wrap(array);
        return toList(doubles);
    }

    /**
     * Преобразование массива дробных чисел в список.
     * @author Namespace Stedd
     * @param array массив дробных чисел
     * @return список
     */
    public static List<Float> toList(float... array) {
        Float[] floats = wrap(array);
        return toList(floats);
    }

    /**
     * Преобразование списка в строку с разделителем.
     * @author Namespace Stedd
     * @param list список
     * @param delimiter разделитель
     * @return строчный список
     * @param <T> универсальный параметр типа
     */
    public static <T> String toListString(List<T> list, String delimiter) {
        return ExoString.toListString(list, delimiter);
    }

    /**
     * Проверка карты на заполненность.
     * @author Namespace Stedd
     * @param map карта
     * @return показатель заполненности списка
     * @param <K> универсальный типовой ключ
     * @param <V> универсальное типовое значение
     */
    public static <K, V> boolean isNotNull(Map<K, V> map) {
        return map != null && !map.isEmpty();
    }

    /**
     * Преобразование карты в строку с разделителем.
     * @author Namespace Stedd
     * @param map карта
     * @param delimiter разделитель
     * @return строчное представление списка
     * @param <K> универсальный типовой ключ
     * @param <V> универсальное типовое значение
     */
    public static <K, V> String toMapString(Map<K, V> map, String delimiter) {
        return toMapString(map, delimiter, "\n");
    }

    /**
     * Преобразование карты в строку с разделителем.
     * @author Namespace Stedd
     * @param map карта
     * @param keyValueDelimiter разделитель пары "ключ-значение"
     * @param pairDelimiter разделитель пар
     * @return строчное представление списка
     * @param <K> универсальный типовой ключ
     * @param <V> универсальное типовое значение
     */
    public static <K, V> String toMapString(Map<K, V> map, String keyValueDelimiter, String pairDelimiter) {
        StringBuilder string = new StringBuilder();
        for (K k : map.keySet()) {
            string.append(k.toString()).append(keyValueDelimiter).append(map.get(k)).append(pairDelimiter);
        }
        return (!string.isEmpty() ? string.substring(0, string.length() - pairDelimiter.length()) : string).toString();
    }

    /**
     * Преобразование массива в JSON-массив.
     * @author Namespace Stedd
     * @param array массив
     * @return массив JSON-объектов
     * @param <T> универсальный параметр типа
     */
    @SafeVarargs
    public static <T> String toJsonArray(T... array) {
        return Converter.json.toJson(array);
    }

}
