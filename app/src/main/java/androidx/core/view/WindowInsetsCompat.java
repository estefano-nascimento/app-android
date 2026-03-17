package androidx.core.view;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import androidx.core.graphics.Insets;
import androidx.core.util.HalfKt$$ExternalSyntheticApiModelOutline0;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Preconditions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class WindowInsetsCompat {
    public static final WindowInsetsCompat ColorUtils;
    private final Impl ColorUtilsCompanion;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            ColorUtils = Impl30.CONSUMED;
        } else {
            ColorUtils = Impl.CONSUMED;
        }
    }

    private WindowInsetsCompat(WindowInsets windowInsets) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.ColorUtilsCompanion = new Impl30(this, windowInsets);
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.ColorUtilsCompanion = new Impl29(this, windowInsets);
        } else if (Build.VERSION.SDK_INT >= 28) {
            this.ColorUtilsCompanion = new Impl28(this, windowInsets);
        } else {
            this.ColorUtilsCompanion = new Impl21(this, windowInsets);
        }
    }

    public WindowInsetsCompat(WindowInsetsCompat windowInsetsCompat) {
        if (windowInsetsCompat != null) {
            Impl impl = windowInsetsCompat.ColorUtilsCompanion;
            if (Build.VERSION.SDK_INT >= 30 && (impl instanceof Impl30)) {
                this.ColorUtilsCompanion = new Impl30(this, (Impl30) impl);
            } else if (Build.VERSION.SDK_INT >= 29 && (impl instanceof Impl29)) {
                this.ColorUtilsCompanion = new Impl29(this, (Impl29) impl);
            } else if (Build.VERSION.SDK_INT >= 28 && (impl instanceof Impl28)) {
                this.ColorUtilsCompanion = new Impl28(this, (Impl28) impl);
            } else if (impl instanceof Impl21) {
                this.ColorUtilsCompanion = new Impl21(this, (Impl21) impl);
            } else if (impl instanceof Impl20) {
                this.ColorUtilsCompanion = new Impl20(this, (Impl20) impl);
            } else {
                this.ColorUtilsCompanion = new Impl(this);
            }
            impl.copyWindowDataInto(this);
            return;
        }
        this.ColorUtilsCompanion = new Impl(this);
    }

    public static WindowInsetsCompat ColorUtilsCompanion(WindowInsets windowInsets) {
        return ColorUtilsCompanion(windowInsets, null);
    }

    public static WindowInsetsCompat ColorUtilsCompanion(WindowInsets windowInsets, View view) {
        WindowInsetsCompat windowInsetsCompat = new WindowInsetsCompat((WindowInsets) Preconditions.IsEnabledMessage(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            windowInsetsCompat.FlutterError(ViewCompat.ICustomTabsCallbackStubProxy(view));
            windowInsetsCompat.IsEnabledMessageCompanion(view.getRootView());
        }
        return windowInsetsCompat;
    }

    @Deprecated
    public int Messages_gKt() {
        return this.ColorUtilsCompanion.getSystemWindowInsets().IsEnabledMessageCompanion;
    }

    @Deprecated
    public int WakelockPlusApiCodec() {
        return this.ColorUtilsCompanion.getSystemWindowInsets().IsEnabledMessage;
    }

    @Deprecated
    public int WakelockPlusApi() {
        return this.ColorUtilsCompanion.getSystemWindowInsets().FlutterError;
    }

    @Deprecated
    public int ToggleMessageCompanion() {
        return this.ColorUtilsCompanion.getSystemWindowInsets().ColorUtils;
    }

    @Deprecated
    public boolean WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return !this.ColorUtilsCompanion.getSystemWindowInsets().equals(Insets.ColorUtilsCompanion);
    }

    public boolean WakelockPlusApiCompanioncodec2() {
        return this.ColorUtilsCompanion.isConsumed();
    }

    @Deprecated
    public WindowInsetsCompat IsEnabledMessage() {
        return this.ColorUtilsCompanion.consumeSystemWindowInsets();
    }

    @Deprecated
    public WindowInsetsCompat ColorUtilsCompanion(int i, int i2, int i3, int i4) {
        return new Builder(this).IsEnabledMessageCompanion(Insets.ColorUtils(i, i2, i3, i4)).IsEnabledMessageCompanion();
    }

    @Deprecated
    public WindowInsetsCompat IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion.consumeStableInsets();
    }

    public DisplayCutoutCompat ColorUtilsCompanion() {
        return this.ColorUtilsCompanion.getDisplayCutout();
    }

    @Deprecated
    public WindowInsetsCompat ColorUtils() {
        return this.ColorUtilsCompanion.consumeDisplayCutout();
    }

    @Deprecated
    public Insets ToggleMessage() {
        return this.ColorUtilsCompanion.getStableInsets();
    }

    @Deprecated
    public Insets FlutterError() {
        return this.ColorUtilsCompanion.getMandatorySystemGestureInsets();
    }

    @Deprecated
    public Insets WakelockPlusApiCompanion() {
        return this.ColorUtilsCompanion.getSystemGestureInsets();
    }

    public WindowInsetsCompat IsEnabledMessageCompanion(int i, int i2, int i3, int i4) {
        return this.ColorUtilsCompanion.inset(i, i2, i3, i4);
    }

    public Insets IsEnabledMessageCompanion(int i) {
        return this.ColorUtilsCompanion.getInsets(i);
    }

    public Insets FlutterError(int i) {
        return this.ColorUtilsCompanion.getInsetsIgnoringVisibility(i);
    }

    public boolean IsEnabledMessage(int i) {
        return this.ColorUtilsCompanion.isVisible(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof WindowInsetsCompat) {
            return ObjectsCompat.IsEnabledMessageCompanion(this.ColorUtilsCompanion, ((WindowInsetsCompat) obj).ColorUtilsCompanion);
        }
        return false;
    }

    public int hashCode() {
        Impl impl = this.ColorUtilsCompanion;
        if (impl == null) {
            return 0;
        }
        return impl.hashCode();
    }

    public WindowInsets ArtificialStackFrames() {
        Impl impl = this.ColorUtilsCompanion;
        if (impl instanceof Impl20) {
            return ((Impl20) impl).mPlatformInsets;
        }
        return null;
    }

    static class Impl {
        static final WindowInsetsCompat CONSUMED = new Builder().IsEnabledMessageCompanion().ColorUtils().IsEnabledMessageCompanion().IsEnabledMessage();
        final WindowInsetsCompat mHost;

        WindowInsetsCompat consumeDisplayCutout() {
            return this.mHost;
        }

        WindowInsetsCompat consumeStableInsets() {
            return this.mHost;
        }

        WindowInsetsCompat consumeSystemWindowInsets() {
            return this.mHost;
        }

        void copyRootViewBounds(View view) {
        }

        void copyWindowDataInto(WindowInsetsCompat windowInsetsCompat) {
        }

        DisplayCutoutCompat getDisplayCutout() {
            return null;
        }

        WindowInsetsCompat inset(int i, int i2, int i3, int i4) {
            return CONSUMED;
        }

        boolean isConsumed() {
            return false;
        }

        boolean isRound() {
            return false;
        }

        boolean isVisible(int i) {
            return true;
        }

        public void setOverriddenInsets(Insets[] insetsArr) {
        }

        void setRootViewData(Insets insets) {
        }

        void setRootWindowInsets(WindowInsetsCompat windowInsetsCompat) {
        }

        public void setStableInsets(Insets insets) {
        }

        Impl(WindowInsetsCompat windowInsetsCompat) {
            this.mHost = windowInsetsCompat;
        }

        Insets getSystemWindowInsets() {
            return Insets.ColorUtilsCompanion;
        }

        Insets getStableInsets() {
            return Insets.ColorUtilsCompanion;
        }

        Insets getSystemGestureInsets() {
            return getSystemWindowInsets();
        }

        Insets getMandatorySystemGestureInsets() {
            return getSystemWindowInsets();
        }

        Insets getTappableElementInsets() {
            return getSystemWindowInsets();
        }

        Insets getInsets(int i) {
            return Insets.ColorUtilsCompanion;
        }

        Insets getInsetsIgnoringVisibility(int i) {
            if ((i & 8) != 0) {
                throw new IllegalArgumentException("Unable to query the maximum insets for IME");
            }
            return Insets.ColorUtilsCompanion;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Impl)) {
                return false;
            }
            Impl impl = (Impl) obj;
            return isRound() == impl.isRound() && isConsumed() == impl.isConsumed() && ObjectsCompat.IsEnabledMessageCompanion(getSystemWindowInsets(), impl.getSystemWindowInsets()) && ObjectsCompat.IsEnabledMessageCompanion(getStableInsets(), impl.getStableInsets()) && ObjectsCompat.IsEnabledMessageCompanion(getDisplayCutout(), impl.getDisplayCutout());
        }

        public int hashCode() {
            return ObjectsCompat.IsEnabledMessage(Boolean.valueOf(isRound()), Boolean.valueOf(isConsumed()), getSystemWindowInsets(), getStableInsets(), getDisplayCutout());
        }
    }

    static class Impl20 extends Impl {
        private static Class<?> sAttachInfoClass = null;
        private static Field sAttachInfoField = null;
        private static Method sGetViewRootImplMethod = null;
        private static Field sVisibleInsetsField = null;
        private static boolean sVisibleRectReflectionFetched = false;
        private Insets[] mOverriddenInsets;
        final WindowInsets mPlatformInsets;
        Insets mRootViewVisibleInsets;
        private WindowInsetsCompat mRootWindowInsets;
        private Insets mSystemWindowInsets;

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        public void setOverriddenInsets(Insets[] insetsArr) {
            this.mOverriddenInsets = insetsArr;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        void setRootViewData(Insets insets) {
            this.mRootViewVisibleInsets = insets;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        void setRootWindowInsets(WindowInsetsCompat windowInsetsCompat) {
            this.mRootWindowInsets = windowInsetsCompat;
        }

        Impl20(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
            super(windowInsetsCompat);
            this.mSystemWindowInsets = null;
            this.mPlatformInsets = windowInsets;
        }

        Impl20(WindowInsetsCompat windowInsetsCompat, Impl20 impl20) {
            this(windowInsetsCompat, new WindowInsets(impl20.mPlatformInsets));
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        boolean isRound() {
            return this.mPlatformInsets.isRound();
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        public Insets getInsets(int i) {
            return getInsets(i, false);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        public Insets getInsetsIgnoringVisibility(int i) {
            return getInsets(i, true);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        boolean isVisible(int i) {
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0 && !isTypeVisible(i2)) {
                    return false;
                }
            }
            return true;
        }

        private Insets getInsets(int i, boolean z) {
            Insets insetsIsEnabledMessageCompanion = Insets.ColorUtilsCompanion;
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0) {
                    insetsIsEnabledMessageCompanion = Insets.IsEnabledMessageCompanion(insetsIsEnabledMessageCompanion, getInsetsForType(i2, z));
                }
            }
            return insetsIsEnabledMessageCompanion;
        }

        protected Insets getInsetsForType(int i, boolean z) {
            Insets insetsToggleMessage;
            DisplayCutoutCompat displayCutout;
            if (i == 1) {
                if (z) {
                    return Insets.ColorUtils(0, Math.max(getRootStableInsets().IsEnabledMessage, getSystemWindowInsets().IsEnabledMessage), 0, 0);
                }
                return Insets.ColorUtils(0, getSystemWindowInsets().IsEnabledMessage, 0, 0);
            }
            if (i == 2) {
                if (z) {
                    Insets rootStableInsets = getRootStableInsets();
                    Insets stableInsets = getStableInsets();
                    return Insets.ColorUtils(Math.max(rootStableInsets.IsEnabledMessageCompanion, stableInsets.IsEnabledMessageCompanion), 0, Math.max(rootStableInsets.FlutterError, stableInsets.FlutterError), Math.max(rootStableInsets.ColorUtils, stableInsets.ColorUtils));
                }
                Insets systemWindowInsets = getSystemWindowInsets();
                WindowInsetsCompat windowInsetsCompat = this.mRootWindowInsets;
                insetsToggleMessage = windowInsetsCompat != null ? windowInsetsCompat.ToggleMessage() : null;
                int iMin = systemWindowInsets.ColorUtils;
                if (insetsToggleMessage != null) {
                    iMin = Math.min(iMin, insetsToggleMessage.ColorUtils);
                }
                return Insets.ColorUtils(systemWindowInsets.IsEnabledMessageCompanion, 0, systemWindowInsets.FlutterError, iMin);
            }
            if (i == 8) {
                Insets[] insetsArr = this.mOverriddenInsets;
                insetsToggleMessage = insetsArr != null ? insetsArr[Type.IsEnabledMessageCompanion(8)] : null;
                if (insetsToggleMessage != null) {
                    return insetsToggleMessage;
                }
                Insets systemWindowInsets2 = getSystemWindowInsets();
                Insets rootStableInsets2 = getRootStableInsets();
                if (systemWindowInsets2.ColorUtils > rootStableInsets2.ColorUtils) {
                    return Insets.ColorUtils(0, 0, 0, systemWindowInsets2.ColorUtils);
                }
                Insets insets = this.mRootViewVisibleInsets;
                if (insets != null && !insets.equals(Insets.ColorUtilsCompanion) && this.mRootViewVisibleInsets.ColorUtils > rootStableInsets2.ColorUtils) {
                    return Insets.ColorUtils(0, 0, 0, this.mRootViewVisibleInsets.ColorUtils);
                }
                return Insets.ColorUtilsCompanion;
            }
            if (i == 16) {
                return getSystemGestureInsets();
            }
            if (i == 32) {
                return getMandatorySystemGestureInsets();
            }
            if (i == 64) {
                return getTappableElementInsets();
            }
            if (i != 128) {
                return Insets.ColorUtilsCompanion;
            }
            WindowInsetsCompat windowInsetsCompat2 = this.mRootWindowInsets;
            if (windowInsetsCompat2 != null) {
                displayCutout = windowInsetsCompat2.ColorUtilsCompanion();
            } else {
                displayCutout = getDisplayCutout();
            }
            if (displayCutout != null) {
                return Insets.ColorUtils(displayCutout.FlutterError(), displayCutout.ColorUtilsCompanion(), displayCutout.ColorUtils(), displayCutout.IsEnabledMessage());
            }
            return Insets.ColorUtilsCompanion;
        }

        protected boolean isTypeVisible(int i) {
            if (i != 1 && i != 2) {
                if (i == 4) {
                    return false;
                }
                if (i != 8 && i != 128) {
                    return true;
                }
            }
            return !getInsetsForType(i, false).equals(Insets.ColorUtilsCompanion);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        final Insets getSystemWindowInsets() {
            if (this.mSystemWindowInsets == null) {
                this.mSystemWindowInsets = Insets.ColorUtils(this.mPlatformInsets.getSystemWindowInsetLeft(), this.mPlatformInsets.getSystemWindowInsetTop(), this.mPlatformInsets.getSystemWindowInsetRight(), this.mPlatformInsets.getSystemWindowInsetBottom());
            }
            return this.mSystemWindowInsets;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        WindowInsetsCompat inset(int i, int i2, int i3, int i4) {
            Builder builder = new Builder(WindowInsetsCompat.ColorUtilsCompanion(this.mPlatformInsets));
            builder.IsEnabledMessageCompanion(WindowInsetsCompat.IsEnabledMessageCompanion(getSystemWindowInsets(), i, i2, i3, i4));
            builder.ColorUtilsCompanion(WindowInsetsCompat.IsEnabledMessageCompanion(getStableInsets(), i, i2, i3, i4));
            return builder.IsEnabledMessageCompanion();
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        void copyWindowDataInto(WindowInsetsCompat windowInsetsCompat) {
            windowInsetsCompat.FlutterError(this.mRootWindowInsets);
            windowInsetsCompat.ColorUtils(this.mRootViewVisibleInsets);
        }

        private Insets getRootStableInsets() {
            WindowInsetsCompat windowInsetsCompat = this.mRootWindowInsets;
            if (windowInsetsCompat != null) {
                return windowInsetsCompat.ToggleMessage();
            }
            return Insets.ColorUtilsCompanion;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        void copyRootViewBounds(View view) {
            Insets visibleInsets = getVisibleInsets(view);
            if (visibleInsets == null) {
                visibleInsets = Insets.ColorUtilsCompanion;
            }
            setRootViewData(visibleInsets);
        }

        private Insets getVisibleInsets(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!sVisibleRectReflectionFetched) {
                loadReflectionField();
            }
            Method method = sGetViewRootImplMethod;
            if (method != null && sAttachInfoClass != null && sVisibleInsetsField != null) {
                try {
                    Object objInvoke = method.invoke(view, new Object[0]);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) sVisibleInsetsField.get(sAttachInfoField.get(objInvoke));
                    if (rect != null) {
                        return Insets.FlutterError(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }

        private static void loadReflectionField() {
            try {
                sGetViewRootImplMethod = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                sAttachInfoClass = cls;
                sVisibleInsetsField = cls.getDeclaredField("mVisibleInsets");
                sAttachInfoField = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                sVisibleInsetsField.setAccessible(true);
                sAttachInfoField.setAccessible(true);
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
            sVisibleRectReflectionFetched = true;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.mRootViewVisibleInsets, ((Impl20) obj).mRootViewVisibleInsets);
            }
            return false;
        }
    }

    static class Impl21 extends Impl20 {
        private Insets mStableInsets;

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        public void setStableInsets(Insets insets) {
            this.mStableInsets = insets;
        }

        Impl21(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
            this.mStableInsets = null;
        }

        Impl21(WindowInsetsCompat windowInsetsCompat, Impl21 impl21) {
            super(windowInsetsCompat, impl21);
            this.mStableInsets = null;
            this.mStableInsets = impl21.mStableInsets;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        boolean isConsumed() {
            return this.mPlatformInsets.isConsumed();
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        WindowInsetsCompat consumeStableInsets() {
            return WindowInsetsCompat.ColorUtilsCompanion(this.mPlatformInsets.consumeStableInsets());
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        WindowInsetsCompat consumeSystemWindowInsets() {
            return WindowInsetsCompat.ColorUtilsCompanion(this.mPlatformInsets.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        final Insets getStableInsets() {
            if (this.mStableInsets == null) {
                this.mStableInsets = Insets.ColorUtils(this.mPlatformInsets.getStableInsetLeft(), this.mPlatformInsets.getStableInsetTop(), this.mPlatformInsets.getStableInsetRight(), this.mPlatformInsets.getStableInsetBottom());
            }
            return this.mStableInsets;
        }
    }

    static class Impl28 extends Impl21 {
        Impl28(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
        }

        Impl28(WindowInsetsCompat windowInsetsCompat, Impl28 impl28) {
            super(windowInsetsCompat, impl28);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        DisplayCutoutCompat getDisplayCutout() {
            return DisplayCutoutCompat.kb_(this.mPlatformInsets.getDisplayCutout());
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        WindowInsetsCompat consumeDisplayCutout() {
            return WindowInsetsCompat.ColorUtilsCompanion(this.mPlatformInsets.consumeDisplayCutout());
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Impl28)) {
                return false;
            }
            Impl28 impl28 = (Impl28) obj;
            return Objects.equals(this.mPlatformInsets, impl28.mPlatformInsets) && Objects.equals(this.mRootViewVisibleInsets, impl28.mRootViewVisibleInsets);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        public int hashCode() {
            return this.mPlatformInsets.hashCode();
        }
    }

    static class Impl29 extends Impl28 {
        private Insets mMandatorySystemGestureInsets;
        private Insets mSystemGestureInsets;
        private Insets mTappableElementInsets;

        @Override // androidx.core.view.WindowInsetsCompat.Impl21, androidx.core.view.WindowInsetsCompat.Impl
        public void setStableInsets(Insets insets) {
        }

        Impl29(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
            this.mSystemGestureInsets = null;
            this.mMandatorySystemGestureInsets = null;
            this.mTappableElementInsets = null;
        }

        Impl29(WindowInsetsCompat windowInsetsCompat, Impl29 impl29) {
            super(windowInsetsCompat, impl29);
            this.mSystemGestureInsets = null;
            this.mMandatorySystemGestureInsets = null;
            this.mTappableElementInsets = null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        Insets getSystemGestureInsets() {
            if (this.mSystemGestureInsets == null) {
                this.mSystemGestureInsets = Insets.is_(this.mPlatformInsets.getSystemGestureInsets());
            }
            return this.mSystemGestureInsets;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        Insets getMandatorySystemGestureInsets() {
            if (this.mMandatorySystemGestureInsets == null) {
                this.mMandatorySystemGestureInsets = Insets.is_(this.mPlatformInsets.getMandatorySystemGestureInsets());
            }
            return this.mMandatorySystemGestureInsets;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl
        Insets getTappableElementInsets() {
            if (this.mTappableElementInsets == null) {
                this.mTappableElementInsets = Insets.is_(this.mPlatformInsets.getTappableElementInsets());
            }
            return this.mTappableElementInsets;
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        WindowInsetsCompat inset(int i, int i2, int i3, int i4) {
            return WindowInsetsCompat.ColorUtilsCompanion(this.mPlatformInsets.inset(i, i2, i3, i4));
        }
    }

    static Insets IsEnabledMessageCompanion(Insets insets, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, insets.IsEnabledMessageCompanion - i);
        int iMax2 = Math.max(0, insets.IsEnabledMessage - i2);
        int iMax3 = Math.max(0, insets.FlutterError - i3);
        int iMax4 = Math.max(0, insets.ColorUtils - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? insets : Insets.ColorUtils(iMax, iMax2, iMax3, iMax4);
    }

    static class Impl30 extends Impl29 {
        static final WindowInsetsCompat CONSUMED = WindowInsetsCompat.ColorUtilsCompanion(WindowInsets.CONSUMED);

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        final void copyRootViewBounds(View view) {
        }

        Impl30(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
        }

        Impl30(WindowInsetsCompat windowInsetsCompat, Impl30 impl30) {
            super(windowInsetsCompat, impl30);
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        public Insets getInsets(int i) {
            return Insets.is_(this.mPlatformInsets.getInsets(TypeImpl30.ColorUtilsCompanion(i)));
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        public Insets getInsetsIgnoringVisibility(int i) {
            return Insets.is_(this.mPlatformInsets.getInsetsIgnoringVisibility(TypeImpl30.ColorUtilsCompanion(i)));
        }

        @Override // androidx.core.view.WindowInsetsCompat.Impl20, androidx.core.view.WindowInsetsCompat.Impl
        public boolean isVisible(int i) {
            return this.mPlatformInsets.isVisible(TypeImpl30.ColorUtilsCompanion(i));
        }
    }

    public static final class Builder {
        private final BuilderImpl IsEnabledMessage;

        public Builder() {
            if (Build.VERSION.SDK_INT >= 30) {
                this.IsEnabledMessage = new BuilderImpl30();
            } else if (Build.VERSION.SDK_INT >= 29) {
                this.IsEnabledMessage = new BuilderImpl29();
            } else {
                this.IsEnabledMessage = new BuilderImpl20();
            }
        }

        public Builder(WindowInsetsCompat windowInsetsCompat) {
            if (Build.VERSION.SDK_INT >= 30) {
                this.IsEnabledMessage = new BuilderImpl30(windowInsetsCompat);
            } else if (Build.VERSION.SDK_INT >= 29) {
                this.IsEnabledMessage = new BuilderImpl29(windowInsetsCompat);
            } else {
                this.IsEnabledMessage = new BuilderImpl20(windowInsetsCompat);
            }
        }

        @Deprecated
        public final Builder IsEnabledMessageCompanion(Insets insets) {
            this.IsEnabledMessage.IsEnabledMessageCompanion(insets);
            return this;
        }

        public final Builder ColorUtilsCompanion(int i, Insets insets) {
            this.IsEnabledMessage.IsEnabledMessage(i, insets);
            return this;
        }

        @Deprecated
        public final Builder ColorUtilsCompanion(Insets insets) {
            this.IsEnabledMessage.ColorUtils(insets);
            return this;
        }

        public final WindowInsetsCompat IsEnabledMessageCompanion() {
            return this.IsEnabledMessage.IsEnabledMessageCompanion();
        }
    }

    static class BuilderImpl {
        private final WindowInsetsCompat FlutterError;
        Insets[] IsEnabledMessage;

        void ColorUtils(Insets insets) {
        }

        void ColorUtilsCompanion(Insets insets) {
        }

        void FlutterError(Insets insets) {
        }

        void IsEnabledMessage(Insets insets) {
        }

        void IsEnabledMessageCompanion(Insets insets) {
        }

        BuilderImpl() {
            this(new WindowInsetsCompat((WindowInsetsCompat) null));
        }

        BuilderImpl(WindowInsetsCompat windowInsetsCompat) {
            this.FlutterError = windowInsetsCompat;
        }

        void IsEnabledMessage(int i, Insets insets) {
            if (this.IsEnabledMessage == null) {
                this.IsEnabledMessage = new Insets[9];
            }
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0) {
                    this.IsEnabledMessage[Type.IsEnabledMessageCompanion(i2)] = insets;
                }
            }
        }

        protected final void FlutterError() {
            Insets[] insetsArr = this.IsEnabledMessage;
            if (insetsArr != null) {
                Insets insetsIsEnabledMessageCompanion = insetsArr[Type.IsEnabledMessageCompanion(1)];
                Insets insetsIsEnabledMessageCompanion2 = this.IsEnabledMessage[Type.IsEnabledMessageCompanion(2)];
                if (insetsIsEnabledMessageCompanion2 == null) {
                    insetsIsEnabledMessageCompanion2 = this.FlutterError.IsEnabledMessageCompanion(2);
                }
                if (insetsIsEnabledMessageCompanion == null) {
                    insetsIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion(1);
                }
                IsEnabledMessageCompanion(Insets.IsEnabledMessageCompanion(insetsIsEnabledMessageCompanion, insetsIsEnabledMessageCompanion2));
                Insets insets = this.IsEnabledMessage[Type.IsEnabledMessageCompanion(16)];
                if (insets != null) {
                    ColorUtilsCompanion(insets);
                }
                Insets insets2 = this.IsEnabledMessage[Type.IsEnabledMessageCompanion(32)];
                if (insets2 != null) {
                    IsEnabledMessage(insets2);
                }
                Insets insets3 = this.IsEnabledMessage[Type.IsEnabledMessageCompanion(64)];
                if (insets3 != null) {
                    FlutterError(insets3);
                }
            }
        }

        WindowInsetsCompat IsEnabledMessageCompanion() {
            FlutterError();
            return this.FlutterError;
        }
    }

    void ColorUtilsCompanion(Insets[] insetsArr) {
        this.ColorUtilsCompanion.setOverriddenInsets(insetsArr);
    }

    static class BuilderImpl20 extends BuilderImpl {
        private static Field ColorUtils = null;
        private static boolean ColorUtilsCompanion = false;
        private static boolean FlutterError = false;
        private static Constructor<WindowInsets> IsEnabledMessageCompanion;
        private Insets Messages_gKt;
        private WindowInsets WakelockPlusApi;

        BuilderImpl20() {
            this.WakelockPlusApi = ColorUtilsCompanion();
        }

        BuilderImpl20(WindowInsetsCompat windowInsetsCompat) {
            super(windowInsetsCompat);
            this.WakelockPlusApi = windowInsetsCompat.ArtificialStackFrames();
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        void IsEnabledMessageCompanion(Insets insets) {
            WindowInsets windowInsets = this.WakelockPlusApi;
            if (windowInsets != null) {
                this.WakelockPlusApi = windowInsets.replaceSystemWindowInsets(insets.IsEnabledMessageCompanion, insets.IsEnabledMessage, insets.FlutterError, insets.ColorUtils);
            }
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        WindowInsetsCompat IsEnabledMessageCompanion() {
            FlutterError();
            WindowInsetsCompat windowInsetsCompatColorUtilsCompanion = WindowInsetsCompat.ColorUtilsCompanion(this.WakelockPlusApi);
            windowInsetsCompatColorUtilsCompanion.ColorUtilsCompanion(this.IsEnabledMessage);
            windowInsetsCompatColorUtilsCompanion.FlutterError(this.Messages_gKt);
            return windowInsetsCompatColorUtilsCompanion;
        }

        private static WindowInsets ColorUtilsCompanion() {
            if (!ColorUtilsCompanion) {
                try {
                    ColorUtils = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException unused) {
                }
                ColorUtilsCompanion = true;
            }
            Field field = ColorUtils;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException unused2) {
                }
            }
            if (!FlutterError) {
                try {
                    IsEnabledMessageCompanion = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException unused3) {
                }
                FlutterError = true;
            }
            Constructor<WindowInsets> constructor = IsEnabledMessageCompanion;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException unused4) {
                }
            }
            return null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        void ColorUtils(Insets insets) {
            this.Messages_gKt = insets;
        }
    }

    void FlutterError(Insets insets) {
        this.ColorUtilsCompanion.setStableInsets(insets);
    }

    static class BuilderImpl29 extends BuilderImpl {
        final WindowInsets.Builder IsEnabledMessageCompanion;

        BuilderImpl29() {
            this.IsEnabledMessageCompanion = HalfKt$$ExternalSyntheticApiModelOutline0.jp_();
        }

        BuilderImpl29(WindowInsetsCompat windowInsetsCompat) {
            WindowInsets.Builder builderJp_;
            super(windowInsetsCompat);
            WindowInsets windowInsetsArtificialStackFrames = windowInsetsCompat.ArtificialStackFrames();
            if (windowInsetsArtificialStackFrames != null) {
                builderJp_ = HalfKt$$ExternalSyntheticApiModelOutline0.jr_(windowInsetsArtificialStackFrames);
            } else {
                builderJp_ = HalfKt$$ExternalSyntheticApiModelOutline0.jp_();
            }
            this.IsEnabledMessageCompanion = builderJp_;
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        void IsEnabledMessageCompanion(Insets insets) {
            this.IsEnabledMessageCompanion.setSystemWindowInsets(Insets.Api29Impl.it_(insets.IsEnabledMessageCompanion, insets.IsEnabledMessage, insets.FlutterError, insets.ColorUtils));
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        void ColorUtilsCompanion(Insets insets) {
            this.IsEnabledMessageCompanion.setSystemGestureInsets(Insets.Api29Impl.it_(insets.IsEnabledMessageCompanion, insets.IsEnabledMessage, insets.FlutterError, insets.ColorUtils));
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        void IsEnabledMessage(Insets insets) {
            this.IsEnabledMessageCompanion.setMandatorySystemGestureInsets(Insets.Api29Impl.it_(insets.IsEnabledMessageCompanion, insets.IsEnabledMessage, insets.FlutterError, insets.ColorUtils));
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        void FlutterError(Insets insets) {
            this.IsEnabledMessageCompanion.setTappableElementInsets(Insets.Api29Impl.it_(insets.IsEnabledMessageCompanion, insets.IsEnabledMessage, insets.FlutterError, insets.ColorUtils));
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        void ColorUtils(Insets insets) {
            this.IsEnabledMessageCompanion.setStableInsets(Insets.Api29Impl.it_(insets.IsEnabledMessageCompanion, insets.IsEnabledMessage, insets.FlutterError, insets.ColorUtils));
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        WindowInsetsCompat IsEnabledMessageCompanion() {
            FlutterError();
            WindowInsetsCompat windowInsetsCompatColorUtilsCompanion = WindowInsetsCompat.ColorUtilsCompanion(this.IsEnabledMessageCompanion.build());
            windowInsetsCompatColorUtilsCompanion.ColorUtilsCompanion(this.IsEnabledMessage);
            return windowInsetsCompatColorUtilsCompanion;
        }
    }

    static class BuilderImpl30 extends BuilderImpl29 {
        BuilderImpl30() {
        }

        BuilderImpl30(WindowInsetsCompat windowInsetsCompat) {
            super(windowInsetsCompat);
        }

        @Override // androidx.core.view.WindowInsetsCompat.BuilderImpl
        void IsEnabledMessage(int i, Insets insets) {
            this.IsEnabledMessageCompanion.setInsets(TypeImpl30.ColorUtilsCompanion(i), Insets.Api29Impl.it_(insets.IsEnabledMessageCompanion, insets.IsEnabledMessage, insets.FlutterError, insets.ColorUtils));
        }
    }

    public static final class Type {

        @Retention(RetentionPolicy.SOURCE)
        public @interface InsetsType {
        }

        public static int ColorUtils() {
            return 8;
        }

        public static int ColorUtilsCompanion() {
            return 128;
        }

        public static int FlutterError() {
            return 2;
        }

        public static int IsEnabledMessage() {
            return 32;
        }

        public static int IsEnabledMessageCompanion() {
            return 4;
        }

        public static int Messages_gKt() {
            return 7;
        }

        public static int ToggleMessage() {
            return 16;
        }

        public static int WakelockPlusApi() {
            return 1;
        }

        public static int WakelockPlusApiCompanion() {
            return 64;
        }

        private Type() {
        }

        static int IsEnabledMessageCompanion(int i) {
            if (i == 1) {
                return 0;
            }
            if (i == 2) {
                return 1;
            }
            if (i == 4) {
                return 2;
            }
            if (i == 8) {
                return 3;
            }
            if (i == 16) {
                return 4;
            }
            if (i == 32) {
                return 5;
            }
            if (i == 64) {
                return 6;
            }
            if (i == 128) {
                return 7;
            }
            if (i == 256) {
                return 8;
            }
            StringBuilder sb = new StringBuilder("type needs to be >= FIRST and <= LAST, type=");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    static final class TypeImpl30 {
        private TypeImpl30() {
        }

        static int ColorUtilsCompanion(int i) {
            int iStatusBars;
            int i2 = 0;
            for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                if ((i & i3) != 0) {
                    if (i3 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i3 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i3 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i3 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i3 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i3 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i3 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i3 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i2 |= iStatusBars;
                }
            }
            return i2;
        }
    }

    void FlutterError(WindowInsetsCompat windowInsetsCompat) {
        this.ColorUtilsCompanion.setRootWindowInsets(windowInsetsCompat);
    }

    void ColorUtils(Insets insets) {
        this.ColorUtilsCompanion.setRootViewData(insets);
    }

    void IsEnabledMessageCompanion(View view) {
        this.ColorUtilsCompanion.copyRootViewBounds(view);
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api21ReflectionHolder {
        private static Field ColorUtilsCompanion;
        private static boolean FlutterError;
        private static Field IsEnabledMessage;
        private static Field IsEnabledMessageCompanion;

        private Api21ReflectionHolder() {
        }

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                ColorUtilsCompanion = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                IsEnabledMessageCompanion = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                IsEnabledMessage = declaredField3;
                declaredField3.setAccessible(true);
                FlutterError = true;
            } catch (ReflectiveOperationException e) {
                e.getMessage();
            }
        }
    }
}
