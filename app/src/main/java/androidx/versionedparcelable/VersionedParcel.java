package androidx.versionedparcelable;

import android.os.Parcelable;
import androidx.collection.ArrayMap;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public abstract class VersionedParcel {
    protected final ArrayMap<String, Method> ColorUtils;
    protected final ArrayMap<String, Class> ColorUtilsCompanion;
    protected final ArrayMap<String, Method> FlutterError;

    protected abstract void ColorUtils();

    protected abstract void ColorUtils(int i);

    protected abstract void ColorUtils(String str);

    public void ColorUtils(boolean z, boolean z2) {
    }

    protected abstract VersionedParcel ColorUtilsCompanion();

    public boolean FlutterError() {
        return false;
    }

    protected abstract boolean FlutterError(int i);

    protected abstract void IsEnabledMessage(int i);

    protected abstract void IsEnabledMessage(Parcelable parcelable);

    protected abstract void IsEnabledMessage(byte[] bArr);

    protected abstract boolean IsEnabledMessage();

    protected abstract void IsEnabledMessageCompanion(CharSequence charSequence);

    protected abstract void IsEnabledMessageCompanion(boolean z);

    protected abstract byte[] IsEnabledMessageCompanion();

    protected abstract CharSequence Messages_gKt();

    protected abstract String ToggleMessage();

    protected abstract int ToggleMessageCompanion();

    protected abstract <T extends Parcelable> T WakelockPlusApi();

    public VersionedParcel(ArrayMap<String, Method> arrayMap, ArrayMap<String, Method> arrayMap2, ArrayMap<String, Class> arrayMap3) {
        this.ColorUtils = arrayMap;
        this.FlutterError = arrayMap2;
        this.ColorUtilsCompanion = arrayMap3;
    }

    public final void ColorUtils(boolean z, int i) {
        IsEnabledMessage(i);
        IsEnabledMessageCompanion(z);
    }

    public final void ColorUtilsCompanion(byte[] bArr) {
        IsEnabledMessage(2);
        IsEnabledMessage(bArr);
    }

    public final void IsEnabledMessageCompanion(CharSequence charSequence, int i) {
        IsEnabledMessage(i);
        IsEnabledMessageCompanion(charSequence);
    }

    public final void ColorUtils(int i, int i2) {
        IsEnabledMessage(i2);
        ColorUtils(i);
    }

    public final void ColorUtilsCompanion(String str, int i) {
        IsEnabledMessage(i);
        ColorUtils(str);
    }

    public final void ColorUtilsCompanion(Parcelable parcelable, int i) {
        IsEnabledMessage(i);
        IsEnabledMessage(parcelable);
    }

    public final boolean ColorUtilsCompanion(boolean z, int i) {
        return !FlutterError(i) ? z : IsEnabledMessage();
    }

    public final int FlutterError(int i, int i2) {
        return !FlutterError(i2) ? i : ToggleMessageCompanion();
    }

    public final String ColorUtils(String str, int i) {
        return !FlutterError(i) ? str : ToggleMessage();
    }

    public final byte[] FlutterError(byte[] bArr) {
        return !FlutterError(2) ? bArr : IsEnabledMessageCompanion();
    }

    public final <T extends Parcelable> T ColorUtils(T t, int i) {
        return !FlutterError(i) ? t : (T) WakelockPlusApi();
    }

    public final CharSequence FlutterError(CharSequence charSequence, int i) {
        return !FlutterError(i) ? charSequence : Messages_gKt();
    }

    public final void FlutterError(VersionedParcelable versionedParcelable) {
        IsEnabledMessage(1);
        IsEnabledMessage(versionedParcelable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void IsEnabledMessage(VersionedParcelable versionedParcelable) {
        if (versionedParcelable == null) {
            ColorUtils((String) null);
            return;
        }
        try {
            ColorUtils(IsEnabledMessageCompanion((Class<? extends VersionedParcelable>) versionedParcelable.getClass()).getName());
            VersionedParcel versionedParcelColorUtilsCompanion = ColorUtilsCompanion();
            try {
                Class<?> cls = versionedParcelable.getClass();
                Method declaredMethod = this.FlutterError.get(cls.getName());
                if (declaredMethod == null) {
                    declaredMethod = IsEnabledMessageCompanion((Class<? extends VersionedParcelable>) cls).getDeclaredMethod("write", cls, VersionedParcel.class);
                    this.FlutterError.put(cls.getName(), declaredMethod);
                }
                declaredMethod.invoke(null, versionedParcelable, versionedParcelColorUtilsCompanion);
                versionedParcelColorUtilsCompanion.ColorUtils();
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            StringBuilder sb = new StringBuilder();
            sb.append(versionedParcelable.getClass().getSimpleName());
            sb.append(" does not have a Parcelizer");
            throw new RuntimeException(sb.toString(), e5);
        }
    }

    public final <T extends VersionedParcelable> T ColorUtilsCompanion(T t) {
        if (!FlutterError(1)) {
            return t;
        }
        String strToggleMessage = ToggleMessage();
        if (strToggleMessage == null) {
            return null;
        }
        return (T) IsEnabledMessage(strToggleMessage, ColorUtilsCompanion());
    }

    protected final <T extends VersionedParcelable> T WakelockPlusApiCompanion() {
        String strToggleMessage = ToggleMessage();
        if (strToggleMessage == null) {
            return null;
        }
        return (T) IsEnabledMessage(strToggleMessage, ColorUtilsCompanion());
    }

    /* JADX INFO: renamed from: androidx.versionedparcelable.VersionedParcel$1, reason: invalid class name */
    class AnonymousClass1 extends ObjectInputStream {
        @Override // java.io.ObjectInputStream
        protected Class<?> resolveClass(ObjectStreamClass objectStreamClass) throws ClassNotFoundException, IOException {
            Class<?> cls = Class.forName(objectStreamClass.getName(), false, getClass().getClassLoader());
            return cls != null ? cls : super.resolveClass(objectStreamClass);
        }
    }

    private <T extends VersionedParcelable> T IsEnabledMessage(String str, VersionedParcel versionedParcel) {
        try {
            Method declaredMethod = this.ColorUtils.get(str);
            if (declaredMethod == null) {
                declaredMethod = Class.forName(str, true, VersionedParcel.class.getClassLoader()).getDeclaredMethod("read", VersionedParcel.class);
                this.ColorUtils.put(str, declaredMethod);
            }
            return (T) declaredMethod.invoke(null, versionedParcel);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    private Class IsEnabledMessageCompanion(Class<? extends VersionedParcelable> cls) throws ClassNotFoundException {
        Class cls2 = this.ColorUtilsCompanion.get(cls.getName());
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        this.ColorUtilsCompanion.put(cls.getName(), cls3);
        return cls3;
    }

    public static class ParcelException extends RuntimeException {
        public ParcelException(Throwable th) {
            super(th);
        }
    }
}
