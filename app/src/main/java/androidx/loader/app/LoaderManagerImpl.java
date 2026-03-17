package androidx.loader.app;

import android.os.Bundle;
import android.os.Looper;
import androidx.collection.SparseArrayCompat;
import androidx.core.util.DebugUtils;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.view.LifecycleOwner;
import androidx.view.MutableLiveData;
import androidx.view.Observer;
import androidx.view.ViewModel;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.viewmodel.CreationExtras;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes2.dex */
class LoaderManagerImpl extends LoaderManager {
    static boolean IsEnabledMessage = false;
    private final LifecycleOwner ColorUtilsCompanion;
    private final LoaderViewModel IsEnabledMessageCompanion;

    public static class LoaderInfo<D> extends MutableLiveData<D> implements Loader.OnLoadCompleteListener<D> {
        final Loader<D> ColorUtils;
        final int ColorUtilsCompanion;
        Loader<D> FlutterError;
        final Bundle IsEnabledMessage;
        LoaderObserver<D> IsEnabledMessageCompanion;
        private LifecycleOwner Messages_gKt;

        @Override // androidx.view.LiveData
        public void onActive() {
            boolean z = LoaderManagerImpl.IsEnabledMessage;
            this.ColorUtils.WakelockPlusApiCodec();
        }

        @Override // androidx.view.LiveData
        public void onInactive() {
            boolean z = LoaderManagerImpl.IsEnabledMessage;
            this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda0();
        }

        final void IsEnabledMessageCompanion() {
            LifecycleOwner lifecycleOwner = this.Messages_gKt;
            LoaderObserver<D> loaderObserver = this.IsEnabledMessageCompanion;
            if (lifecycleOwner == null || loaderObserver == null) {
                return;
            }
            super.removeObserver(loaderObserver);
            observe(lifecycleOwner, loaderObserver);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.view.LiveData
        public void removeObserver(Observer<? super D> observer) {
            super.removeObserver(observer);
            this.Messages_gKt = null;
            this.IsEnabledMessageCompanion = null;
        }

        @Override // androidx.loader.content.Loader.OnLoadCompleteListener
        public final void FlutterError(D d) {
            boolean z = LoaderManagerImpl.IsEnabledMessage;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                setValue(d);
            } else {
                boolean z2 = LoaderManagerImpl.IsEnabledMessage;
                postValue(d);
            }
        }

        @Override // androidx.view.MutableLiveData, androidx.view.LiveData
        public void setValue(D d) {
            super.setValue(d);
            Loader<D> loader = this.FlutterError;
            if (loader != null) {
                loader.ArtificialStackFrames();
                this.FlutterError = null;
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.ColorUtilsCompanion);
            sb.append(" : ");
            DebugUtils.FlutterError(this.ColorUtils, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    static class LoaderObserver<D> implements Observer<D> {
        boolean ColorUtils;
        final Loader<D> FlutterError;
        final LoaderManager.LoaderCallbacks<D> IsEnabledMessage;

        @Override // androidx.view.Observer
        public void onChanged(D d) {
            if (LoaderManagerImpl.IsEnabledMessage) {
                Loader.ColorUtilsCompanion(d);
            }
            this.ColorUtils = true;
        }

        public String toString() {
            return this.IsEnabledMessage.toString();
        }
    }

    static class LoaderViewModel extends ViewModel {
        private static final ViewModelProvider.Factory FlutterError = new ViewModelProvider.Factory() { // from class: androidx.loader.app.LoaderManagerImpl.LoaderViewModel.1
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> cls) {
                return new LoaderViewModel();
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }
        };
        SparseArrayCompat<LoaderInfo> IsEnabledMessageCompanion = new SparseArrayCompat<>();
        private boolean ColorUtils = false;

        LoaderViewModel() {
        }

        static LoaderViewModel IsEnabledMessageCompanion(ViewModelStore viewModelStore) {
            return (LoaderViewModel) new ViewModelProvider(viewModelStore, FlutterError).get(LoaderViewModel.class);
        }

        @Override // androidx.view.ViewModel
        public void onCleared() {
            super.onCleared();
            int iIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage();
            for (int i = 0; i < iIsEnabledMessage; i++) {
                LoaderInfo loaderInfoWakelockPlusApiCompanion = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion(i);
                boolean z = LoaderManagerImpl.IsEnabledMessage;
                loaderInfoWakelockPlusApiCompanion.ColorUtils.ToggleMessageCompanion();
                loaderInfoWakelockPlusApiCompanion.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
                LoaderObserver<D> loaderObserver = loaderInfoWakelockPlusApiCompanion.IsEnabledMessageCompanion;
                if (loaderObserver != 0) {
                    loaderInfoWakelockPlusApiCompanion.removeObserver(loaderObserver);
                    if (loaderObserver.ColorUtils) {
                        if (LoaderManagerImpl.IsEnabledMessage) {
                            Object obj = loaderObserver.FlutterError;
                        }
                        Object obj2 = loaderObserver.IsEnabledMessage;
                        Object obj3 = loaderObserver.FlutterError;
                    }
                }
                Loader<D> loader = loaderInfoWakelockPlusApiCompanion.ColorUtils;
                Object obj4 = loader._BOUNDARY;
                if (obj4 == null) {
                    throw new IllegalStateException("No listener register");
                }
                if (obj4 == loaderInfoWakelockPlusApiCompanion) {
                    loader._BOUNDARY = null;
                    if (loaderObserver != 0) {
                        boolean z2 = loaderObserver.ColorUtils;
                    }
                    loaderInfoWakelockPlusApiCompanion.ColorUtils.ArtificialStackFrames();
                    Object obj5 = loaderInfoWakelockPlusApiCompanion.FlutterError;
                } else {
                    throw new IllegalArgumentException("Attempting to unregister the wrong listener");
                }
            }
            this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        }
    }

    LoaderManagerImpl(LifecycleOwner lifecycleOwner, ViewModelStore viewModelStore) {
        this.ColorUtilsCompanion = lifecycleOwner;
        this.IsEnabledMessageCompanion = LoaderViewModel.IsEnabledMessageCompanion(viewModelStore);
    }

    @Override // androidx.loader.app.LoaderManager
    public final void ColorUtils() {
        LoaderViewModel loaderViewModel = this.IsEnabledMessageCompanion;
        int iIsEnabledMessage = loaderViewModel.IsEnabledMessageCompanion.IsEnabledMessage();
        for (int i = 0; i < iIsEnabledMessage; i++) {
            loaderViewModel.IsEnabledMessageCompanion.WakelockPlusApiCompanion(i).IsEnabledMessageCompanion();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        DebugUtils.FlutterError(this.ColorUtilsCompanion, sb);
        sb.append("}}");
        return sb.toString();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.loader.app.LoaderManager
    @Deprecated
    public final void ColorUtilsCompanion(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        LoaderViewModel loaderViewModel = this.IsEnabledMessageCompanion;
        if (loaderViewModel.IsEnabledMessageCompanion.IsEnabledMessage() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("    ");
            String string = sb.toString();
            for (int i = 0; i < loaderViewModel.IsEnabledMessageCompanion.IsEnabledMessage(); i++) {
                LoaderInfo loaderInfoWakelockPlusApiCompanion = loaderViewModel.IsEnabledMessageCompanion.WakelockPlusApiCompanion(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(loaderViewModel.IsEnabledMessageCompanion.ColorUtilsCompanion(i));
                printWriter.print(": ");
                printWriter.println(loaderInfoWakelockPlusApiCompanion.toString());
                printWriter.print(string);
                printWriter.print("mId=");
                printWriter.print(loaderInfoWakelockPlusApiCompanion.ColorUtilsCompanion);
                printWriter.print(" mArgs=");
                printWriter.println(loaderInfoWakelockPlusApiCompanion.IsEnabledMessage);
                printWriter.print(string);
                printWriter.print("mLoader=");
                printWriter.println(loaderInfoWakelockPlusApiCompanion.ColorUtils);
                Loader<D> loader = loaderInfoWakelockPlusApiCompanion.ColorUtils;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string);
                sb2.append("  ");
                loader.FlutterError(sb2.toString(), fileDescriptor, printWriter, strArr);
                if (loaderInfoWakelockPlusApiCompanion.IsEnabledMessageCompanion != null) {
                    printWriter.print(string);
                    printWriter.print("mCallbacks=");
                    printWriter.println(loaderInfoWakelockPlusApiCompanion.IsEnabledMessageCompanion);
                    LoaderObserver<D> loaderObserver = loaderInfoWakelockPlusApiCompanion.IsEnabledMessageCompanion;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(string);
                    sb3.append("  ");
                    printWriter.print(sb3.toString());
                    printWriter.print("mDeliveredData=");
                    printWriter.println(loaderObserver.ColorUtils);
                }
                printWriter.print(string);
                printWriter.print("mData=");
                Object obj = loaderInfoWakelockPlusApiCompanion.ColorUtils;
                printWriter.println(Loader.ColorUtilsCompanion(loaderInfoWakelockPlusApiCompanion.getValue()));
                printWriter.print(string);
                printWriter.print("mStarted=");
                printWriter.println(loaderInfoWakelockPlusApiCompanion.hasActiveObservers());
            }
        }
    }
}
