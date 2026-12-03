package baritone.api.command.argument;

import baritone.api.command.datatypes.IDatatype;
import baritone.api.command.datatypes.IDatatypeFor;
import baritone.api.command.datatypes.IDatatypePost;
import baritone.api.command.exception.CommandException;
import baritone.api.command.exception.CommandInvalidTypeException;
import baritone.api.command.exception.CommandNotEnoughArgumentsException;
import baritone.api.command.exception.CommandTooManyArgumentsException;
import java.util.Deque;
import java.util.LinkedList;
import java.util.stream.Stream;

public interface IArgConsumer {
   <T, O> T peekDatatype(IDatatypePost<T, O> var1, O var2) throws CommandInvalidTypeException, CommandNotEnoughArgumentsException;

   <T> T peekAsOrNull(Class<T> var1, int var2) throws CommandNotEnoughArgumentsException;

   <T, O, D extends IDatatypePost<T, O>> T peekDatatypePostOrNull(D var1, O var2);

   void requireExactly(int var1) throws CommandException;

   <E extends Enum<?>> E peekEnum(Class<E> var1) throws CommandNotEnoughArgumentsException, CommandInvalidTypeException;

   <T> T peekAsOrDefault(Class<T> var1, T var2, int var3) throws CommandNotEnoughArgumentsException;

   String peekString(int var1) throws CommandNotEnoughArgumentsException;

   <T> T peekDatatypeOrNull(IDatatypeFor<T> var1);

   <T, O> T peekDatatype(IDatatypePost<T, O> var1) throws CommandInvalidTypeException, CommandNotEnoughArgumentsException;

   String getString() throws CommandNotEnoughArgumentsException;

   <T> T getAsOrNull(Class<T> var1) throws CommandNotEnoughArgumentsException;

   boolean hasConsumed();

   <T extends IDatatype> Stream<String> tabCompleteDatatype(T var1);

   ICommandArgument consumed();

   boolean hasAny();

   void requireMax(int var1) throws CommandTooManyArgumentsException;

   <T, O, D extends IDatatypePost<T, O>> T getDatatypePostOrNull(D var1, O var2);

   <T, O, D extends IDatatypePost<T, O>> T peekDatatypePostOrDefault(D var1, O var2, T var3);

   <T, O, D extends IDatatypePost<T, O>> T peekDatatypePost(D var1, O var2) throws CommandNotEnoughArgumentsException, CommandInvalidTypeException;

   <E extends Enum<?>> E getEnumOrNull(Class<E> var1) throws CommandNotEnoughArgumentsException;

   <E extends Enum<?>> E peekEnum(Class<E> var1, int var2) throws CommandNotEnoughArgumentsException, CommandInvalidTypeException;

   boolean is(Class<?> var1) throws CommandNotEnoughArgumentsException;

   <T, D extends IDatatypeFor<T>> T peekDatatypeForOrDefault(Class<D> var1, T var2);

   <T, O, D extends IDatatypePost<T, O>> T getDatatypePostOrDefault(D var1, O var2, T var3);

   boolean hasExactlyOne();

   boolean hasAtMost(int var1);

   <E extends Enum<?>> E peekEnumOrNull(Class<E> var1) throws CommandNotEnoughArgumentsException;

   String consumedString();

   <E extends Enum<?>> E getEnum(Class<E> var1) throws CommandNotEnoughArgumentsException, CommandInvalidTypeException;

   String peekString() throws CommandNotEnoughArgumentsException;

   boolean hasAtMostOne();

   <T, O> T peekDatatypeOrNull(IDatatypePost<T, O> var1);

   <T> T peekAsOrNull(Class<T> var1) throws CommandNotEnoughArgumentsException;

   ICommandArgument peek(int var1) throws CommandNotEnoughArgumentsException;

   String rawRest();

   <T, D extends IDatatypeFor<T>> T peekDatatypeForOrNull(Class<D> var1);

   <T> T peekDatatype(IDatatypeFor<T> var1) throws CommandInvalidTypeException, CommandNotEnoughArgumentsException;

   <T, O, D extends IDatatypePost<T, O>> T getDatatypePost(D var1, O var2) throws CommandInvalidTypeException, CommandNotEnoughArgumentsException;

   <T> T peekAsOrDefault(Class<T> var1, T var2) throws CommandNotEnoughArgumentsException;

   IArgConsumer copy();

   <T> T peekAs(Class<T> var1, int var2) throws CommandNotEnoughArgumentsException, CommandInvalidTypeException;

   boolean is(Class<?> var1, int var2) throws CommandNotEnoughArgumentsException;

   <E extends Enum<?>> E getEnumOrDefault(Class<E> var1, E var2) throws CommandNotEnoughArgumentsException;

   boolean hasExactly(int var1);

   ICommandArgument peek() throws CommandNotEnoughArgumentsException;

   <T, D extends IDatatypeFor<T>> T peekDatatypeFor(Class<D> var1);

   ICommandArgument get() throws CommandNotEnoughArgumentsException;

   Deque<ICommandArgument> getConsumed();

   <T> T getAs(Class<T> var1) throws CommandInvalidTypeException, CommandNotEnoughArgumentsException;

   boolean has(int var1);

   <T, D extends IDatatypeFor<T>> T getDatatypeFor(D var1) throws CommandNotEnoughArgumentsException, CommandInvalidTypeException;

   <T, D extends IDatatypeFor<T>> T getDatatypeForOrNull(D var1);

   <E extends Enum<?>> E peekEnumOrNull(Class<E> var1, int var2) throws CommandNotEnoughArgumentsException;

   LinkedList<ICommandArgument> getArgs();

   <T, D extends IDatatypeFor<T>> T getDatatypeForOrDefault(D var1, T var2);

   <T> T getAsOrDefault(Class<T> var1, T var2) throws CommandNotEnoughArgumentsException;

   <T> T peekAs(Class<T> var1) throws CommandInvalidTypeException, CommandNotEnoughArgumentsException;

   void requireMin(int var1) throws CommandNotEnoughArgumentsException;
}
