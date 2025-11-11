The Optional class in Java is a container object used to contain a value that may or may not be present. It is a part of the `java.util` package and was introduced in Java 8 to help reduce the number of null references and avoid NullPointerException.

  empty(): Returns an empty `Optional` instance.
  of(): Returns an `Optional` with the specified present non-null value.
  ofNullable(): Returns an `Optional` describing the specified value, if non-null, otherwise returns an empty `Optional`.
  get(): If a value is present, returns the value, otherwise throws `NoSuchElementException`.
  isPresent(): Returns `true` if there is a value present, otherwise `false`.
  ifPresent(): If a value is present, performs the given action with the value, otherwise does nothing.
  orElse(): Returns the value if present, otherwise returns `other`.
  orElseGet(): Returns the value if present, otherwise invokes the supplier and returns the result.
  orElseThrow(): Returns the contained value, if present, otherwise throws `NoSuchElementException`.
  orElseThrow(): Returns the contained value, if present, otherwise throws an exception produced by the exception supplying function.
  