package com.orvigas.kiss.construction.violation;

/**
 * Generic self-referential builder base class, parameterized so fluent setters declared
 * on concrete subtypes can be chained after methods declared here.
 *
 * @param <T> type under construction
 * @param <B> concrete builder subtype
 * @author orvigas@gmail.com
 */
public abstract class AbstractBuilder<T, B extends AbstractBuilder<T, B>> {

    /**
     * Returns this builder cast to its concrete subtype.
     *
     * @return this builder, as its concrete subtype
     */
    protected abstract B self();

    /**
     * Builds the target object from the state accumulated so far.
     *
     * @return the constructed object
     */
    public abstract T build();
}
