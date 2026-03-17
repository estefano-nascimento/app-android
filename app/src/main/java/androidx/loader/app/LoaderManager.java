package androidx.loader.app;

import androidx.view.LifecycleOwner;
import androidx.view.ViewModelStoreOwner;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes2.dex */
public abstract class LoaderManager {

    public interface LoaderCallbacks<D> {
    }

    public abstract void ColorUtils();

    @Deprecated
    public abstract void ColorUtilsCompanion(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public static <T extends LifecycleOwner & ViewModelStoreOwner> LoaderManager IsEnabledMessage(T t) {
        return new LoaderManagerImpl(t, t.getViewModelStore());
    }
}
