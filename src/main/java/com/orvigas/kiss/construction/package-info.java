/**
 * Object construction scenario for the KISS principle demonstration.
 *
 * <p>{@code UserProfile} is a plain four-field value object. The {@code violation} package
 * builds it through a generic, self-referential builder base class meant for large objects
 * with many optional fields and subclass hierarchies; the {@code solution} package builds
 * it with a Java record.
 */
package com.orvigas.kiss.construction;
