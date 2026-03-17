package androidx.webkit.internal;

import androidx.webkit.ScriptHandler;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.ScriptHandlerBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes2.dex */
public class ScriptHandlerImpl implements ScriptHandler {
    private final ScriptHandlerBoundaryInterface FlutterError;

    private ScriptHandlerImpl(ScriptHandlerBoundaryInterface scriptHandlerBoundaryInterface) {
        this.FlutterError = scriptHandlerBoundaryInterface;
    }

    @Override // androidx.webkit.ScriptHandler
    public final void FlutterError() {
        this.FlutterError.remove();
    }

    public static ScriptHandlerImpl ColorUtilsCompanion(InvocationHandler invocationHandler) {
        return new ScriptHandlerImpl((ScriptHandlerBoundaryInterface) BoundaryInterfaceReflectionUtil.ColorUtils(ScriptHandlerBoundaryInterface.class, invocationHandler));
    }
}
