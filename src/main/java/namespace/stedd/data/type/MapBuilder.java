package namespace.stedd.data.type;

import java.util.HashMap;
import java.util.Map;

/**
 * Конструктор карты.
 * @author Namespace Stedd
 * @param <K> тип данных ключа карты
 * @param <V> тип данных значения карты
 * @param <D> тип данных выходного класса
 */
public abstract class MapBuilder<K, V, D> {

    /**
     * Данные карты.
     */
    protected final Map<K, V> data;

    /**
     * Создание Конструктора карты.
     * @author Namespace Stedd
     */
    public MapBuilder() {
        this.data = new HashMap<>();
    }

    /**
     * Добавление данных в карту.
     * @author Namespace Stedd
     * @param key ключ
     * @param value значение
     * @return Конструктор карты
     * @param <T> универсальный параметр типа
     */
    public <T extends MapBuilder<K, V, D>> T put(K key, V value) {
        this.data.put(key, value);
        // noinspection unchecked
        return (T) this;
    }

    /**
     * Формирование выходного класса.
     * @author Namespace Stedd
     * @return выходной класс
     */
    public abstract D build();

}
