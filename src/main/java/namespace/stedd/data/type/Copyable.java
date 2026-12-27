package namespace.stedd.data.type;

/**
 * Интерфейс копируемого класса.
 * @author Namespace Stedd
 * @param <T> реализующий интерфейс тип
 */
public interface Copyable<T extends Copyable<?>> {

    /**
     * Копирование объекта.
     * @author Namespace Stedd
     * @return копия объекта
     */
    T copy();

}
