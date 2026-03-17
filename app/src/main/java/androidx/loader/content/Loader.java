package androidx.loader.content;

import android.content.Context;
import android.database.ContentObserver;
import androidx.core.util.DebugUtils;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes2.dex */
public class Loader<D> {
    Context CoroutineDebuggingKt;
    boolean ICustomTabsCallback;
    boolean ICustomTabsCallbackDefault;
    boolean ICustomTabsCallbackStub;
    boolean WakelockPlusApiCodec;
    public boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    public OnLoadCompleteListener<D> _BOUNDARY;
    int _CREATION;

    /* JADX INFO: loaded from: classes6.dex */
    public interface OnLoadCanceledListener<D> {
    }

    public interface OnLoadCompleteListener<D> {
        void FlutterError(D d);
    }

    protected void ColorUtils() {
    }

    protected boolean ColorUtilsCompanion() {
        return false;
    }

    protected void Messages_gKt() {
    }

    protected void WakelockPlusApi() {
    }

    protected void WakelockPlusApiCompanion() {
    }

    /* JADX INFO: loaded from: classes6.dex */
    public final class ForceLoadContentObserver extends ContentObserver {
        final /* synthetic */ Loader IsEnabledMessage;

        @Override // android.database.ContentObserver
        public final boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1();
        }
    }

    public void ColorUtils(D d) {
        OnLoadCompleteListener<D> onLoadCompleteListener = this._BOUNDARY;
        if (onLoadCompleteListener != null) {
            onLoadCompleteListener.FlutterError(d);
        }
    }

    public final void WakelockPlusApiCodec() {
        this.ICustomTabsCallbackStub = true;
        this.ICustomTabsCallbackDefault = false;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
        WakelockPlusApi();
    }

    public final boolean ToggleMessageCompanion() {
        return ColorUtilsCompanion();
    }

    public final void ToggleMessage() {
        ColorUtils();
    }

    public final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        this.ICustomTabsCallbackStub = false;
        WakelockPlusApiCompanion();
    }

    public final void ArtificialStackFrames() {
        Messages_gKt();
        this.ICustomTabsCallbackDefault = true;
        this.ICustomTabsCallbackStub = false;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
        this.WakelockPlusApiCodec = false;
        this.ICustomTabsCallback = false;
    }

    public static String ColorUtilsCompanion(D d) {
        StringBuilder sb = new StringBuilder(64);
        DebugUtils.FlutterError(d, sb);
        sb.append("}");
        return sb.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        DebugUtils.FlutterError(this, sb);
        sb.append(" id=");
        sb.append(this._CREATION);
        sb.append("}");
        return sb.toString();
    }

    @Deprecated
    public void FlutterError(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this._CREATION);
        printWriter.print(" mListener=");
        printWriter.println(this._BOUNDARY);
        if (this.ICustomTabsCallbackStub || this.WakelockPlusApiCodec || this.ICustomTabsCallback) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.ICustomTabsCallbackStub);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.WakelockPlusApiCodec);
            printWriter.print(" mProcessingChange=");
            printWriter.println(this.ICustomTabsCallback);
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 || this.ICustomTabsCallbackDefault) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            printWriter.print(" mReset=");
            printWriter.println(this.ICustomTabsCallbackDefault);
        }
    }

    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        if (!this.ICustomTabsCallbackStub) {
            this.WakelockPlusApiCodec = true;
        } else {
            ColorUtils();
        }
    }
}
