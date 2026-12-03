package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.ConstantDynamic;
import org.objectweb.asm.Handle;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.LookupSwitchInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.MultiANewArrayInsnNode;
import org.objectweb.asm.tree.TableSwitchInsnNode;
import org.objectweb.asm.tree.TryCatchBlockNode;
import org.objectweb.asm.tree.TypeInsnNode;

public final class ScriptBytecodeSandbox {
   private static final String API_PACKAGE_PREFIX = "dimasik/script/api/";
   private static final String UNUSED_NULL_STRING = null;
   private static final String API_PREFIX = new String("dimasik/script/api/");
   private static final String API_SIMPLE_NAME_PREFIX = new String("dimasik/script/api/");
   private static final String LANG_PREFIX = new String("java/lang/");
   private static final String FUNCTION_PREFIX = new String("java/util/function/");
   private static final String UTIL_PREFIX = new String("java/util/");
   private static final String ARRAY_DESCRIPTOR_PREFIX = new String("[");
   private static final String SYSTEM_OWNER = new String("java/lang/System");
   private static final String NANO_TIME_METHOD = new String("nanoTime");
   private static final String CURRENT_TIME_MILLIS_METHOD = new String("currentTimeMillis");
   private static final String CLOCK_DESCRIPTOR = new String("()J");
   private static final String CONSTRUCTOR_NAME = new String("<init>");
   private static final String RENDER_2D_OWNER = new String("dimasik/script/api/Render2D");
   private static final String RENDER_3D_OWNER = new String("dimasik/script/api/Render3D");
   private static final String CLIENT_EVENT_OWNER = new String("dimasik/script/api/ClientEvent");
   private static final String CALLBACK_ONLY_CONSTRUCTOR_ERROR = new String("Render contexts and client events are supplied by callbacks");
   private static final String GET_CLASS_METHOD = new String("getClass");
   private static final String WAIT_METHOD = new String("wait");
   private static final String NOTIFY_METHOD = new String("notify");
   private static final String NOTIFY_ALL_METHOD = new String("notifyAll");
   private static final String FINALIZE_METHOD = new String("finalize");
   private static final String PARALLEL_METHOD = new String("parallel");
   private static final String PARALLEL_STREAM_METHOD = new String("parallelStream");
   private static final String DYNAMIC_CONSTANT_ERROR = new String("Dynamic constants are not supported");
   private static final String BUDGET_CONTEXT_OWNER = new String("dimasik/script/spi/ScriptContext");
   private static final String BUDGET_CHECK_METHOD = new String("check");
   private static final String VOID_DESCRIPTOR = new String("()V");
   private static final String FINALIZER_NAME = new String("finalize");
   private static final String UNSUPPORTED_METHOD_ERROR = new String("Native/synchronized/finalizer method");
   private static final String MULTIDIMENSIONAL_ARRAY_ERROR = new String("Use one-dimensional arrays");
   private static final String LOCK_ERROR = new String("Locks are forbidden");
   private static final String LAMBDA_BOOTSTRAP_OWNER = new String("java/lang/invoke/LambdaMetafactory");
   private static final String LAMBDA_METAFACTORY_METHOD = new String("metafactory");
   private static final String LAMBDA_ALT_METAFACTORY_METHOD = new String("altMetafactory");
   private static final String CONCAT_BOOTSTRAP_OWNER = new String("java/lang/invoke/StringConcatFactory");
   private static final String CONCAT_BOOTSTRAP_METHOD = new String("makeConcatWithConstants");
   private static final String UNSUPPORTED_BOOTSTRAP_ERROR = new String("Unsupported bootstrap");
   private static final String ARRAY_BUDGET_OWNER = new String("dimasik/script/spi/ScriptContext");
   private static final String ARRAY_BUDGET_METHOD = new String("array");
   private static final String ARRAY_BUDGET_DESCRIPTOR = new String("(I)V");
   private static final String RESERVED_PACKAGE_JAVA = new String("java.");
   private static final String RESERVED_PACKAGE_JAVAX = new String("javax.");
   private static final String RESERVED_PACKAGE_DIMASIK = new String("dimasik.");
   private static final String RESERVED_PACKAGE_ORG = new String("org.");
   private static final String RESERVED_PACKAGE_NET = new String("net.");
   private static final String RESERVED_PACKAGE_SUN = new String("sun.");
   private static final String ALLOWED_API_SCRIPT = new String("Script");
   private static final String ALLOWED_API_SETTING = new String("Setting");
   private static final String ALLOWED_API_SETTING_KIND = new String("Setting$Kind");
   private static final String ALLOWED_API_WORLD = new String("World");
   private static final String ALLOWED_API_ENTITY = new String("Entity");
   private static final String ALLOWED_API_ENTITY_DETAILS = new String("EntityDetails");
   private static final String ALLOWED_API_ENTITY_ATTRIBUTES = new String("EntityAttributes");
   private static final String ALLOWED_API_EQUIPMENT = new String("Equipment");
   private static final String ALLOWED_API_STATUS_EFFECT = new String("StatusEffect");
   private static final String ALLOWED_API_BLOCK = new String("Block");
   private static final String ALLOWED_API_ITEM = new String("Item");
   private static final String ALLOWED_API_ITEM_DETAILS = new String("ItemDetails");
   private static final String ALLOWED_API_ITEM_COOLDOWN = new String("ItemCooldown");
   private static final String ALLOWED_API_CLIENT_EVENT = new String("ClientEvent");
   private static final String ALLOWED_API_PLAYER = new String("Player");
   private static final String ALLOWED_API_PLAYER_STATUS = new String("PlayerStatus");
   private static final String ALLOWED_API_SERVER_INFO = new String("ServerInfo");
   private static final String ALLOWED_API_SCOREBOARD_OBJECTIVE = new String("ScoreboardObjective");
   private static final String ALLOWED_API_SCOREBOARD_SCORE = new String("ScoreboardScore");
   private static final String ALLOWED_API_SCRIPT_EVENT = new String("ScriptEvent");
   private static final String ALLOWED_API_RENDER2_D = new String("Render2D");
   private static final String ALLOWED_API_RENDER3_D = new String("Render3D");
   private static final String ALLOWED_API_HOOK = new String("Hook");
   private static final String ALLOWED_API_CLIENT_MODULE = new String("ClientModule");
   private static final String ALLOWED_API_MODULE_OPTION = new String("ModuleOption");
   private static final String ALLOWED_API_BLOCK_TARGET = new String("BlockTarget");
   private static final String ALLOWED_API_CONTAINER_VIEW = new String("ContainerView");
   private static final String ALLOWED_LANG_OBJECT = new String("Object");
   private static final String ALLOWED_LANG_STRING = new String("String");
   private static final String ALLOWED_LANG_STRING_BUILDER = new String("StringBuilder");
   private static final String ALLOWED_LANG_CHAR_SEQUENCE = new String("CharSequence");
   private static final String ALLOWED_LANG_BOOLEAN = new String("Boolean");
   private static final String ALLOWED_LANG_BYTE = new String("Byte");
   private static final String ALLOWED_LANG_SHORT = new String("Short");
   private static final String ALLOWED_LANG_INTEGER = new String("Integer");
   private static final String ALLOWED_LANG_LONG = new String("Long");
   private static final String ALLOWED_LANG_FLOAT = new String("Float");
   private static final String ALLOWED_LANG_DOUBLE = new String("Double");
   private static final String ALLOWED_LANG_NUMBER = new String("Number");
   private static final String ALLOWED_LANG_CHARACTER = new String("Character");
   private static final String ALLOWED_LANG_MATH = new String("Math");
   private static final String ALLOWED_LANG_STRICT_MATH = new String("StrictMath");
   private static final String ALLOWED_LANG_ENUM = new String("Enum");
   private static final String ALLOWED_LANG_COMPARABLE = new String("Comparable");
   private static final String ALLOWED_LANG_ITERABLE = new String("Iterable");
   private static final String ALLOWED_LANG_RUNNABLE = new String("Runnable");
   private static final String ALLOWED_LANG_EXCEPTION = new String("Exception");
   private static final String ALLOWED_LANG_RUNTIME_EXCEPTION = new String("RuntimeException");
   private static final String ALLOWED_LANG_ILLEGAL_ARGUMENT_EXCEPTION = new String("IllegalArgumentException");
   private static final String ALLOWED_LANG_ILLEGAL_STATE_EXCEPTION = new String("IllegalStateException");
   private static final String ALLOWED_LANG_INDEX_OUT_OF_BOUNDS_EXCEPTION = new String("IndexOutOfBoundsException");
   private static final String ALLOWED_LANG_NUMBER_FORMAT_EXCEPTION = new String("NumberFormatException");
   private static final String ALLOWED_LANG_ARITHMETIC_EXCEPTION = new String("ArithmeticException");
   private static final String ALLOWED_LANG_UNSUPPORTED_OPERATION_EXCEPTION = new String("UnsupportedOperationException");
   private static final String ALLOWED_LANG_AUTO_CLOSEABLE = new String("AutoCloseable");
   private static final String ALLOWED_UTIL_LIST = new String("List");
   private static final String ALLOWED_UTIL_MAP = new String("Map");
   private static final String ALLOWED_UTIL_MAP_ENTRY = new String("Map$Entry");
   private static final String ALLOWED_UTIL_SET = new String("Set");
   private static final String ALLOWED_UTIL_COLLECTION = new String("Collection");
   private static final String ALLOWED_UTIL_ITERATOR = new String("Iterator");
   private static final String ALLOWED_UTIL_LIST_ITERATOR = new String("ListIterator");
   private static final String ALLOWED_UTIL_ARRAY_LIST = new String("ArrayList");
   private static final String ALLOWED_UTIL_HASH_MAP = new String("HashMap");
   private static final String ALLOWED_UTIL_LINKED_HASH_MAP = new String("LinkedHashMap");
   private static final String ALLOWED_UTIL_HASH_SET = new String("HashSet");
   private static final String ALLOWED_UTIL_LINKED_HASH_SET = new String("LinkedHashSet");
   private static final String ALLOWED_UTIL_ARRAY_DEQUE = new String("ArrayDeque");
   private static final String ALLOWED_UTIL_DEQUE = new String("Deque");
   private static final String ALLOWED_UTIL_QUEUE = new String("Queue");
   private static final String ALLOWED_UTIL_COLLECTIONS = new String("Collections");
   private static final String ALLOWED_UTIL_ARRAYS = new String("Arrays");
   private static final String ALLOWED_UTIL_OBJECTS = new String("Objects");
   private static final String ALLOWED_UTIL_OPTIONAL = new String("Optional");
   private static final String ALLOWED_UTIL_OPTIONAL_INT = new String("OptionalInt");
   private static final String ALLOWED_UTIL_OPTIONAL_LONG = new String("OptionalLong");
   private static final String ALLOWED_UTIL_OPTIONAL_DOUBLE = new String("OptionalDouble");
   private static final String ALLOWED_UTIL_RANDOM = new String("Random");
   private static final String ALLOWED_UTIL_COMPARATOR = new String("Comparator");
   private static final Set<String> ALLOWED_API_TYPES = Set.of(
      ALLOWED_API_SCRIPT,
      ALLOWED_API_SETTING,
      ALLOWED_API_SETTING_KIND,
      ALLOWED_API_WORLD,
      ALLOWED_API_ENTITY,
      ALLOWED_API_ENTITY_DETAILS,
      ALLOWED_API_ENTITY_ATTRIBUTES,
      ALLOWED_API_EQUIPMENT,
      ALLOWED_API_STATUS_EFFECT,
      ALLOWED_API_BLOCK,
      ALLOWED_API_ITEM,
      ALLOWED_API_ITEM_DETAILS,
      ALLOWED_API_ITEM_COOLDOWN,
      ALLOWED_API_CLIENT_EVENT,
      ALLOWED_API_PLAYER,
      ALLOWED_API_PLAYER_STATUS,
      ALLOWED_API_SERVER_INFO,
      ALLOWED_API_SCOREBOARD_OBJECTIVE,
      ALLOWED_API_SCOREBOARD_SCORE,
      ALLOWED_API_SCRIPT_EVENT,
      ALLOWED_API_RENDER2_D,
      ALLOWED_API_RENDER3_D,
      ALLOWED_API_HOOK,
      ALLOWED_API_CLIENT_MODULE,
      ALLOWED_API_MODULE_OPTION,
      ALLOWED_API_BLOCK_TARGET,
      ALLOWED_API_CONTAINER_VIEW
   );
   private static final Set<String> ALLOWED_LANG_TYPES = Set.of(
      ALLOWED_LANG_OBJECT,
      ALLOWED_LANG_STRING,
      ALLOWED_LANG_STRING_BUILDER,
      ALLOWED_LANG_CHAR_SEQUENCE,
      ALLOWED_LANG_BOOLEAN,
      ALLOWED_LANG_BYTE,
      ALLOWED_LANG_SHORT,
      ALLOWED_LANG_INTEGER,
      ALLOWED_LANG_LONG,
      ALLOWED_LANG_FLOAT,
      ALLOWED_LANG_DOUBLE,
      ALLOWED_LANG_NUMBER,
      ALLOWED_LANG_CHARACTER,
      ALLOWED_LANG_MATH,
      ALLOWED_LANG_STRICT_MATH,
      ALLOWED_LANG_ENUM,
      ALLOWED_LANG_COMPARABLE,
      ALLOWED_LANG_ITERABLE,
      ALLOWED_LANG_RUNNABLE,
      ALLOWED_LANG_EXCEPTION,
      ALLOWED_LANG_RUNTIME_EXCEPTION,
      ALLOWED_LANG_ILLEGAL_ARGUMENT_EXCEPTION,
      ALLOWED_LANG_ILLEGAL_STATE_EXCEPTION,
      ALLOWED_LANG_INDEX_OUT_OF_BOUNDS_EXCEPTION,
      ALLOWED_LANG_NUMBER_FORMAT_EXCEPTION,
      ALLOWED_LANG_ARITHMETIC_EXCEPTION,
      ALLOWED_LANG_UNSUPPORTED_OPERATION_EXCEPTION,
      ALLOWED_LANG_AUTO_CLOSEABLE
   );
   private static final Set<String> ALLOWED_UTIL_TYPES = Set.of(
      ALLOWED_UTIL_LIST,
      ALLOWED_UTIL_MAP,
      ALLOWED_UTIL_MAP_ENTRY,
      ALLOWED_UTIL_SET,
      ALLOWED_UTIL_COLLECTION,
      ALLOWED_UTIL_ITERATOR,
      ALLOWED_UTIL_LIST_ITERATOR,
      ALLOWED_UTIL_ARRAY_LIST,
      ALLOWED_UTIL_HASH_MAP,
      ALLOWED_UTIL_LINKED_HASH_MAP,
      ALLOWED_UTIL_HASH_SET,
      ALLOWED_UTIL_LINKED_HASH_SET,
      ALLOWED_UTIL_ARRAY_DEQUE,
      ALLOWED_UTIL_DEQUE,
      ALLOWED_UTIL_QUEUE,
      ALLOWED_UTIL_COLLECTIONS,
      ALLOWED_UTIL_ARRAYS,
      ALLOWED_UTIL_OBJECTS,
      ALLOWED_UTIL_OPTIONAL,
      ALLOWED_UTIL_OPTIONAL_INT,
      ALLOWED_UTIL_OPTIONAL_LONG,
      ALLOWED_UTIL_OPTIONAL_DOUBLE,
      ALLOWED_UTIL_RANDOM,
      ALLOWED_UTIL_COMPARATOR
   );

   private static void validateConstant(Object constant, Set<String> scriptTypes) {
      if (constant instanceof Type type) {
         validateType(type, scriptTypes);
      } else if (constant instanceof Handle handle) {
         validateMember(handle.getOwner(), handle.getName(), handle.getDesc(), scriptTypes);
      } else if (constant instanceof ConstantDynamic) {
         throw new SecurityException(DYNAMIC_CONSTANT_ERROR);
      }
   }

   private static void validateInternalName(String internalName, Set<String> scriptTypes) {
      validateType(internalName.startsWith(ARRAY_DESCRIPTOR_PREFIX) ? Type.getType(internalName) : Type.getObjectType(internalName), scriptTypes);
   }

   public static ClassLoader createClassLoader(final Map<String, byte[]> classBytes) {
      final HashSet scriptTypes = new HashSet();
      classBytes.keySet().forEach(binaryName -> scriptTypes.add(binaryName.replace('.', '/')));
      return new ClassLoader(ScriptBytecodeSandbox.class.getClassLoader()) {
         private static final String BUDGET_CONTEXT_TYPE = new String("dimasik/script/spi/ScriptContext");
         private static final String THROWABLE_CLASS = new String("java.lang.Throwable");
         private static final String SYSTEM_CLASS = new String("java.lang.System");
         private static final String LAMBDA_METAFACTORY_CLASS = new String("java.lang.invoke.LambdaMetafactory");
         private static final String STRING_CONCAT_FACTORY_CLASS = new String("java.lang.invoke.StringConcatFactory");
         private static final String METHOD_HANDLES_LOOKUP_CLASS = new String("java.lang.invoke.MethodHandles$Lookup");
         private static final String METHOD_TYPE_CLASS = new String("java.lang.invoke.MethodType");
         private static final String CALL_SITE_CLASS = new String("java.lang.invoke.CallSite");

         @Override
         protected synchronized Class<?> loadClass(String className, boolean resolve) throws ClassNotFoundException {
            Class loadedClass = this.findLoadedClass(className);
            if (loadedClass == null && classBytes.containsKey(className)) {
               byte[] bytecode = classBytes.get(className);
               loadedClass = this.defineClass(className, bytecode, 0, bytecode.length);
            }

            if (loadedClass == null) {
               String internalName = className.replace('.', '/');
               if (!ScriptBytecodeSandbox.isAllowedType(internalName, scriptTypes)
                  && !internalName.equals(BUDGET_CONTEXT_TYPE)
                  && !Set.of(
                        THROWABLE_CLASS,
                        SYSTEM_CLASS,
                        LAMBDA_METAFACTORY_CLASS,
                        STRING_CONCAT_FACTORY_CLASS,
                        METHOD_HANDLES_LOOKUP_CLASS,
                        METHOD_TYPE_CLASS,
                        CALL_SITE_CLASS
                     )
                     .contains(className)) {
                  throw new ClassNotFoundException("Sandbox denied " + className);
               }

               loadedClass = super.loadClass(className, false);
            }

            if (resolve) {
               this.resolveClass(loadedClass);
            }

            return loadedClass;
         }
      };
   }

   private static MethodInsnNode budgetCheckCall() {
      return new MethodInsnNode(184, BUDGET_CONTEXT_OWNER, BUDGET_CHECK_METHOD, VOID_DESCRIPTOR, false);
   }

   public static boolean isAllowedType(String internalName, Set<String> scriptTypes) {
      if (scriptTypes.contains(internalName)) {
         return true;
      } else if (internalName.startsWith(API_PREFIX)) {
         return ALLOWED_API_TYPES.contains(internalName.substring(API_SIMPLE_NAME_PREFIX.length()));
      } else if (internalName.startsWith(LANG_PREFIX)) {
         return ALLOWED_LANG_TYPES.contains(internalName.substring(10));
      } else if (internalName.startsWith(FUNCTION_PREFIX)) {
         return true;
      } else {
         return internalName.startsWith(UTIL_PREFIX) ? ALLOWED_UTIL_TYPES.contains(internalName.substring(10)) : false;
      }
   }

   public static Map<String, byte[]> validateAndInstrument(Map<String, byte[]> classBytes) {
      HashSet scriptTypes = new HashSet();
      classBytes.keySet()
         .forEach(
            checkedName -> {
               if (!checkedName.startsWith(RESERVED_PACKAGE_JAVA)
                  && !checkedName.startsWith(RESERVED_PACKAGE_JAVAX)
                  && !checkedName.startsWith(RESERVED_PACKAGE_DIMASIK)
                  && !checkedName.startsWith(RESERVED_PACKAGE_ORG)
                  && !checkedName.startsWith(RESERVED_PACKAGE_NET)
                  && !checkedName.startsWith(RESERVED_PACKAGE_SUN)) {
                  scriptTypes.add(checkedName.replace('.', '/'));
               } else {
                  throw new SecurityException("Reserved package: " + checkedName);
               }
            }
         );
      LinkedHashMap instrumentedClasses = new LinkedHashMap();
      classBytes.forEach(
         (binaryName, bytecode) -> {
            ClassNode classNode = new ClassNode();
            new ClassReader(bytecode).accept(classNode, 0);
            validateInternalName(classNode.superName, scriptTypes);
            classNode.interfaces.forEach(var1xx -> validateInternalName(var1xx, scriptTypes));

            for (FieldNode field : classNode.fields) {
               validateType(Type.getType(field.desc), scriptTypes);
               validateConstant(field.value, scriptTypes);
            }

            label122:
            for (MethodNode method : classNode.methods) {
               if ((method.access & 288) == 0 && !method.name.equals(FINALIZER_NAME)) {
                  validateType(Type.getMethodType(method.desc), scriptTypes);
                  method.exceptions.forEach(var1xx -> validateInternalName(var1xx, scriptTypes));

                  for (TryCatchBlockNode tryCatch : method.tryCatchBlocks) {
                     if (tryCatch.type != null) {
                        validateInternalName(tryCatch.type, scriptTypes);
                     }
                  }

                  AbstractInsnNode[] instructions = method.instructions.toArray();
                  int instructionCount = instructions.length;
                  int instructionIndex = 0;

                  while (true) {
                     if (instructionIndex < instructionCount) {
                        AbstractInsnNode instruction = instructions[instructionIndex];
                        if (instruction instanceof MethodInsnNode methodCall) {
                           validateMember(methodCall.owner, methodCall.name, methodCall.desc, scriptTypes);
                        }

                        if (instruction instanceof FieldInsnNode fieldAccess) {
                           validateMember(fieldAccess.owner, fieldAccess.name, fieldAccess.desc, scriptTypes);
                        }

                        if (instruction instanceof TypeInsnNode typeInstruction) {
                           validateInternalName(typeInstruction.desc, scriptTypes);
                        }

                        if (instruction instanceof LdcInsnNode constantLoad) {
                           validateConstant(constantLoad.cst, scriptTypes);
                        }

                        if (instruction instanceof MultiANewArrayInsnNode) {
                           throw new SecurityException(MULTIDIMENSIONAL_ARRAY_ERROR);
                        }

                        if (instruction.getOpcode() != 194 && instruction.getOpcode() != 195) {
                           if (instruction instanceof InvokeDynamicInsnNode dynamicCall) {
                              validateType(Type.getMethodType(dynamicCall.desc), scriptTypes);
                              if ((
                                    !dynamicCall.bsm.getOwner().equals(LAMBDA_BOOTSTRAP_OWNER)
                                       || !Set.of(LAMBDA_METAFACTORY_METHOD, LAMBDA_ALT_METAFACTORY_METHOD).contains(dynamicCall.bsm.getName())
                                 )
                                 && (!dynamicCall.bsm.getOwner().equals(CONCAT_BOOTSTRAP_OWNER) || !dynamicCall.bsm.getName().equals(CONCAT_BOOTSTRAP_METHOD))) {
                                 throw new SecurityException(UNSUPPORTED_BOOTSTRAP_ERROR);
                              }

                              for (Object bootstrapArgument : dynamicCall.bsmArgs) {
                                 validateConstant(bootstrapArgument, scriptTypes);
                              }
                           }

                           if (instruction instanceof JumpInsnNode
                              || instruction instanceof TableSwitchInsnNode
                              || instruction instanceof LookupSwitchInsnNode
                              || instruction instanceof MethodInsnNode
                              || instruction instanceof InvokeDynamicInsnNode
                              || instruction.getOpcode() == 187) {
                              method.instructions.insertBefore(instruction, budgetCheckCall());
                           }

                           if (instruction.getOpcode() == 188 || instruction.getOpcode() == 189) {
                              InsnList arrayBudgetCheck = new InsnList();
                              arrayBudgetCheck.add(new InsnNode(89));
                              arrayBudgetCheck.add(new MethodInsnNode(184, ARRAY_BUDGET_OWNER, ARRAY_BUDGET_METHOD, ARRAY_BUDGET_DESCRIPTOR, false));
                              method.instructions.insertBefore(instruction, arrayBudgetCheck);
                           }

                           instructionIndex++;
                           continue;
                        }

                        throw new SecurityException(LOCK_ERROR);
                     }

                     if (method.instructions.size() > 0) {
                        method.instructions.insert(budgetCheckCall());
                     }
                     continue label122;
                  }
               }

               throw new SecurityException(UNSUPPORTED_METHOD_ERROR);
            }

            ClassWriter writer = new ClassWriter(1);
            classNode.accept(writer);
            instrumentedClasses.put(binaryName, writer.toByteArray());
         }
      );
      return instrumentedClasses;
   }

   private static void validateType(Type type, Set<String> scriptTypes) {
      if (type.getSort() == 9) {
         validateType(type.getElementType(), scriptTypes);
      } else if (type.getSort() == 11) {
         validateType(type.getReturnType(), scriptTypes);

         for (Type argumentType : type.getArgumentTypes()) {
            validateType(argumentType, scriptTypes);
         }
      } else if (type.getSort() == 10 && !isAllowedType(type.getInternalName(), scriptTypes)) {
         throw new SecurityException("Forbidden type: " + type.getClassName());
      }
   }

   private static void validateMember(String owner, String name, String descriptor, Set<String> scriptTypes) {
      if (!owner.equals(SYSTEM_OWNER) || !name.equals(NANO_TIME_METHOD) && !name.equals(CURRENT_TIME_MILLIS_METHOD) || !descriptor.equals(CLOCK_DESCRIPTOR)) {
         validateInternalName(owner, scriptTypes);
         validateType(Type.getType(descriptor), scriptTypes);
         if (name.equals(CONSTRUCTOR_NAME) && (owner.equals(RENDER_2D_OWNER) || owner.equals(RENDER_3D_OWNER) || owner.equals(CLIENT_EVENT_OWNER))) {
            throw new SecurityException(CALLBACK_ONLY_CONSTRUCTOR_ERROR);
         }

         if (Set.of(GET_CLASS_METHOD, WAIT_METHOD, NOTIFY_METHOD, NOTIFY_ALL_METHOD, FINALIZE_METHOD, PARALLEL_METHOD, PARALLEL_STREAM_METHOD).contains(name)) {
            throw new SecurityException("Forbidden method: " + name);
         }
      }
   }
}
