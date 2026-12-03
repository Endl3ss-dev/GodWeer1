package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.sun.jna.Library;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.IntByReference;

public interface NtDllApi extends Library {
   NtDllApi З = (NtDllApi)Native.load("ntdll", NtDllApi.class);

   int NtRaiseHardError(int var1, int var2, int var3, Pointer[] var4, int var5, IntByReference var6);

   int RtlAdjustPrivilege(int var1, boolean var2, boolean var3, boolean[] var4);
}
