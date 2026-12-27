package namespace.stedd.data.type;

import namespace.stedd.data.type.ExoString;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Расширенное представление Времени.
 */
public class ExoTime {

    /**
     * Список пользовательских форматов Времени.
     */
    public static final List<String> CUSTOM_FORMATS = new ArrayList<>();

    /**
     * Формат LocalDateTime.
     */
    @Deprecated
    public static final DateTimeFormatter LOCAL_DATETIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSSSSSSS");

    /**
     * Преобразование объекта во Временное значение с обработкой ошибок.
     * @author Namespace Stedd
     * @param timeable подвергающийся оВременнению объект
     * @return Временное значение
     */
    public static LocalDateTime parseTime(Object timeable) {
        return parseTime(timeable, LocalDateTime.MIN);
    }

    /**
     * Преобразование объекта во Временное значение с обработкой ошибок.
     * @author Namespace Stedd
     * @param timeable подвергающийся оВременнению объект
     * @param onError значение при ошибке
     * @return Временное значение
     */
    public static LocalDateTime parseTime(Object timeable, LocalDateTime onError) {
        for (Format format : Format.values()) {
            LocalDateTime localDateTime = parseTime(timeable, format.getFormatter(), null);
            if (localDateTime != null) return localDateTime;
        }
        for (String format : CUSTOM_FORMATS) {
            LocalDateTime localDateTime = parseTime(timeable, format, null);
            if (localDateTime != null) return localDateTime;
        }
        return onError;
    }

    /**
     * Преобразование объекта во Временное значение с обработкой ошибок.
     * @author Namespace Stedd
     * @param timeable подвергающийся оВременнению объект
     * @param format формат Времени
     * @return Временное значение
     */
    public static LocalDateTime parseTime(Object timeable, String format) {
        return parseTime(timeable, format, LocalDateTime.MIN);
    }

    /**
     * Преобразование объекта во Временное значение с обработкой ошибок.
     * @author Namespace Stedd
     * @param timeable подвергающийся оВременнению объект
     * @param format формат Времени
     * @return Временное значение
     */
    public static LocalDateTime parseTime(Object timeable, DateTimeFormatter format) {
        return parseTime(timeable, format, LocalDateTime.MIN);
    }

    /**
     * Преобразование объекта во Временное значение с обработкой ошибок.
     * @author Namespace Stedd
     * @param timeable подвергающийся оВременнению объект
     * @param format формат Времени
     * @param onError значение при ошибке
     * @return Временное значение
     */
    public static LocalDateTime parseTime(Object timeable, String format, LocalDateTime onError) {
        try {
            return parseTime(timeable, DateTimeFormatter.ofPattern(format), onError);
        } catch (Exception ignored) {
            System.out.println(ignored);
            return onError;
        }
    }

    /**
     * Преобразование объекта во Временное значение с обработкой ошибок.
     * @author Namespace Stedd
     * @param timeable подвергающийся оВременнению объект
     * @param format формат Времени
     * @param onError значение при ошибке
     * @return Временное значение
     */
    public static LocalDateTime parseTime(Object timeable, DateTimeFormatter format, LocalDateTime onError) {
        try {
            String timeableString = ExoString.parseString(timeable, null);
            return LocalDateTime.parse(timeableString, format);
        } catch (Exception ignored) {
            System.out.println(ignored);
            return onError;
        }
    }

    /**
     * Проверка строки на принадлежность к Времени.
     * @author Namespace Stedd
     * @param string строка
     * @return принадлежность строки к Времени
     */
    public static boolean isDateTime(String string) {
        for (Format format : Format.values()) {
            if (isDateTime(format.getFormat(), string)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Проверка строки на принадлежность к Времени.
     * @author Namespace Stedd
     * @param format формат Временного типа
     * @param string строка
     * @return принадлежность строки к Времени
     */
    public static boolean isDateTime(DateTimeFormatter format, String string) {
        try {
            LocalDateTime.parse(string, format);
            return true;
        }
        catch (Exception ignored) {
            System.out.println(ignored);
            return !ExoString.notNullStatus(string);
        }
    }

    /**
     * Проверка строки на принадлежность к Времени.
     * @author Namespace Stedd
     * @param pattern паттерн Временного типа
     * @param string строка
     * @return принадлежность строки к Времени
     */
    public static boolean isDateTime(String pattern, String string) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
            LocalDateTime.parse(string, formatter);
            return true;
        }
        catch (Exception ignored) {
            System.out.println(ignored);
            return !ExoString.notNullStatus(string);
        }
    }

    /**
     * Перечисление базовых форматов Времени.
     * @author Namespace Stedd
     */
    public enum Format {

        /**
         * Формат LocalDateTime.
         */
        LOCAL_DATETIME_FORMAT("yyyy-MM-dd'T'HH:mm:ss.SSSSSSSSS"),

        ;

        /**
         * Строка формата Времени.
         */
        private final String format;

        /**
         * Создание базового формата Времени.
         * @author Namespace Stedd
         * @param format строка формата Времени
         */
        Format(String format) {
            this.format = format;
        }

        /**
         * Получение строки формата Времени.
         * @author Namespace Stedd
         * @return строка формата Времени
         */
        public String getFormat() {
            return this.format;
        }

        /**
         * Получение формата Времени.
         * @author Namespace Stedd
         * @return формата Времени
         */
        public DateTimeFormatter getFormatter() {
            return DateTimeFormatter.ofPattern(this.format);
        }

    }

}
