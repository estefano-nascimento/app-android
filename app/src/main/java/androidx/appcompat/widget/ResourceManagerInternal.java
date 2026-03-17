package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat;
import androidx.appcompat.resources.Compatibility;
import androidx.appcompat.resources.R;
import androidx.collection.LongSparseArray;
import androidx.collection.LruCache;
import androidx.collection.SimpleArrayMap;
import androidx.collection.SparseArrayCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public final class ResourceManagerInternal {
    private static ResourceManagerInternal ColorUtilsCompanion;
    ResourceManagerHooks ColorUtils;
    final WeakHashMap<Context, LongSparseArray<WeakReference<Drawable.ConstantState>>> FlutterError = new WeakHashMap<>(0);
    private SimpleArrayMap<String, InflateDelegate> Messages_gKt;
    private TypedValue ToggleMessage;
    private boolean ToggleMessageCompanion;
    private WeakHashMap<Context, SparseArrayCompat<ColorStateList>> WakelockPlusApi;
    private SparseArrayCompat<String> WakelockPlusApiCompanion;
    private static final PorterDuff.Mode IsEnabledMessageCompanion = PorterDuff.Mode.SRC_IN;
    private static final ColorFilterLruCache IsEnabledMessage = new ColorFilterLruCache();

    interface InflateDelegate {
        Drawable FlutterError(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    public interface ResourceManagerHooks {
        Drawable ColorUtils(ResourceManagerInternal resourceManagerInternal, Context context, int i);

        ColorStateList ColorUtilsCompanion(Context context, int i);

        PorterDuff.Mode FlutterError(int i);

        boolean FlutterError(Context context, int i, Drawable drawable);

        boolean IsEnabledMessage(Context context, int i, Drawable drawable);
    }

    public static ResourceManagerInternal ColorUtils() {
        ResourceManagerInternal resourceManagerInternal;
        synchronized (ResourceManagerInternal.class) {
            if (ColorUtilsCompanion == null) {
                ResourceManagerInternal resourceManagerInternal2 = new ResourceManagerInternal();
                ColorUtilsCompanion = resourceManagerInternal2;
                if (Build.VERSION.SDK_INT < 24) {
                    VdcInflateDelegate vdcInflateDelegate = new VdcInflateDelegate();
                    if (resourceManagerInternal2.Messages_gKt == null) {
                        resourceManagerInternal2.Messages_gKt = new SimpleArrayMap<>();
                    }
                    resourceManagerInternal2.Messages_gKt.put("vector", vdcInflateDelegate);
                    AvdcInflateDelegate avdcInflateDelegate = new AvdcInflateDelegate();
                    if (resourceManagerInternal2.Messages_gKt == null) {
                        resourceManagerInternal2.Messages_gKt = new SimpleArrayMap<>();
                    }
                    resourceManagerInternal2.Messages_gKt.put("animated-vector", avdcInflateDelegate);
                    AsldcInflateDelegate asldcInflateDelegate = new AsldcInflateDelegate();
                    if (resourceManagerInternal2.Messages_gKt == null) {
                        resourceManagerInternal2.Messages_gKt = new SimpleArrayMap<>();
                    }
                    resourceManagerInternal2.Messages_gKt.put("animated-selector", asldcInflateDelegate);
                    DrawableDelegate drawableDelegate = new DrawableDelegate();
                    if (resourceManagerInternal2.Messages_gKt == null) {
                        resourceManagerInternal2.Messages_gKt = new SimpleArrayMap<>();
                    }
                    resourceManagerInternal2.Messages_gKt.put("drawable", drawableDelegate);
                }
            }
            resourceManagerInternal = ColorUtilsCompanion;
        }
        return resourceManagerInternal;
    }

    public final Drawable IsEnabledMessageCompanion(Context context, int i) {
        Drawable drawableIsEnabledMessage;
        synchronized (this) {
            drawableIsEnabledMessage = IsEnabledMessage(context, i, false);
        }
        return drawableIsEnabledMessage;
    }

    final Drawable IsEnabledMessage(Context context, int i, boolean z) {
        Drawable drawableIsEnabledMessage;
        synchronized (this) {
            if (!this.ToggleMessageCompanion) {
                this.ToggleMessageCompanion = true;
                Drawable drawableIsEnabledMessageCompanion = IsEnabledMessageCompanion(context, R.drawable.ColorUtilsCompanion);
                if (drawableIsEnabledMessageCompanion == null || (!(drawableIsEnabledMessageCompanion instanceof VectorDrawableCompat) && !"android.graphics.drawable.VectorDrawable".equals(drawableIsEnabledMessageCompanion.getClass().getName()))) {
                    this.ToggleMessageCompanion = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableIsEnabledMessage = IsEnabledMessage(context, i);
            if (drawableIsEnabledMessage == null) {
                if (this.ToggleMessage == null) {
                    this.ToggleMessage = new TypedValue();
                }
                TypedValue typedValue = this.ToggleMessage;
                context.getResources().getValue(i, typedValue, true);
                long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
                Drawable drawableColorUtils = ColorUtils(context, j);
                if (drawableColorUtils == null) {
                    ResourceManagerHooks resourceManagerHooks = this.ColorUtils;
                    drawableColorUtils = resourceManagerHooks == null ? null : resourceManagerHooks.ColorUtils(this, context, i);
                    if (drawableColorUtils != null) {
                        drawableColorUtils.setChangingConfigurations(typedValue.changingConfigurations);
                        IsEnabledMessageCompanion(context, j, drawableColorUtils);
                    }
                }
                drawableIsEnabledMessage = drawableColorUtils;
            }
            if (drawableIsEnabledMessage == null) {
                drawableIsEnabledMessage = ContextCompat.getDrawable(context, i);
            }
            if (drawableIsEnabledMessage != null) {
                drawableIsEnabledMessage = IsEnabledMessage(context, i, z, drawableIsEnabledMessage);
            }
            if (drawableIsEnabledMessage != null) {
                DrawableUtils.IsEnabledMessageCompanion(drawableIsEnabledMessage);
            }
        }
        return drawableIsEnabledMessage;
    }

    private Drawable IsEnabledMessage(Context context, int i, boolean z, Drawable drawable) {
        ColorStateList colorStateListColorUtilsCompanion = ColorUtilsCompanion(context, i);
        if (colorStateListColorUtilsCompanion != null) {
            Drawable drawableWakelockPlusApi = DrawableCompat.WakelockPlusApi(drawable.mutate());
            DrawableCompat.ColorUtils(drawableWakelockPlusApi, colorStateListColorUtilsCompanion);
            ResourceManagerHooks resourceManagerHooks = this.ColorUtils;
            PorterDuff.Mode modeFlutterError = resourceManagerHooks != null ? resourceManagerHooks.FlutterError(i) : null;
            if (modeFlutterError == null) {
                return drawableWakelockPlusApi;
            }
            DrawableCompat.FlutterError(drawableWakelockPlusApi, modeFlutterError);
            return drawableWakelockPlusApi;
        }
        ResourceManagerHooks resourceManagerHooks2 = this.ColorUtils;
        if ((resourceManagerHooks2 == null || !resourceManagerHooks2.IsEnabledMessage(context, i, drawable)) && !IsEnabledMessage(context, i, drawable) && z) {
            return null;
        }
        return drawable;
    }

    private Drawable IsEnabledMessage(Context context, int i) {
        int next;
        SimpleArrayMap<String, InflateDelegate> simpleArrayMap = this.Messages_gKt;
        if (simpleArrayMap == null || simpleArrayMap.isEmpty()) {
            return null;
        }
        SparseArrayCompat<String> sparseArrayCompat = this.WakelockPlusApiCompanion;
        if (sparseArrayCompat != null) {
            String strIsEnabledMessageCompanion = sparseArrayCompat.IsEnabledMessageCompanion(i);
            if ("appcompat_skip_skip".equals(strIsEnabledMessageCompanion) || (strIsEnabledMessageCompanion != null && this.Messages_gKt.get(strIsEnabledMessageCompanion) == null)) {
                return null;
            }
        } else {
            this.WakelockPlusApiCompanion = new SparseArrayCompat<>();
        }
        if (this.ToggleMessage == null) {
            this.ToggleMessage = new TypedValue();
        }
        TypedValue typedValue = this.ToggleMessage;
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        Drawable drawableColorUtils = ColorUtils(context, j);
        if (drawableColorUtils != null) {
            return drawableColorUtils;
        }
        if (typedValue.string != null && typedValue.string.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(i, name);
                InflateDelegate inflateDelegate = this.Messages_gKt.get(name);
                if (inflateDelegate != null) {
                    drawableColorUtils = inflateDelegate.FlutterError(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableColorUtils != null) {
                    drawableColorUtils.setChangingConfigurations(typedValue.changingConfigurations);
                    IsEnabledMessageCompanion(context, j, drawableColorUtils);
                }
            } catch (Exception unused) {
            }
        }
        if (drawableColorUtils == null) {
            this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(i, "appcompat_skip_skip");
        }
        return drawableColorUtils;
    }

    private Drawable ColorUtils(Context context, long j) {
        synchronized (this) {
            LongSparseArray<WeakReference<Drawable.ConstantState>> longSparseArray = this.FlutterError.get(context);
            if (longSparseArray == null) {
                return null;
            }
            WeakReference<Drawable.ConstantState> weakReferenceFlutterError = longSparseArray.FlutterError(j);
            if (weakReferenceFlutterError != null) {
                Drawable.ConstantState constantState = weakReferenceFlutterError.get();
                if (constantState != null) {
                    return constantState.newDrawable(context.getResources());
                }
                longSparseArray.ColorUtils(j);
            }
            return null;
        }
    }

    private boolean IsEnabledMessageCompanion(Context context, long j, Drawable drawable) {
        synchronized (this) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            LongSparseArray<WeakReference<Drawable.ConstantState>> longSparseArray = this.FlutterError.get(context);
            if (longSparseArray == null) {
                longSparseArray = new LongSparseArray<>();
                this.FlutterError.put(context, longSparseArray);
            }
            longSparseArray.FlutterError(j, new WeakReference<>(constantState));
            return true;
        }
    }

    final Drawable FlutterError(Context context, VectorEnabledTintResources vectorEnabledTintResources, int i) {
        synchronized (this) {
            Drawable drawableIsEnabledMessage = IsEnabledMessage(context, i);
            if (drawableIsEnabledMessage == null) {
                drawableIsEnabledMessage = vectorEnabledTintResources.IsEnabledMessage(i);
            }
            if (drawableIsEnabledMessage == null) {
                return null;
            }
            return IsEnabledMessage(context, i, false, drawableIsEnabledMessage);
        }
    }

    final boolean IsEnabledMessage(Context context, int i, Drawable drawable) {
        ResourceManagerHooks resourceManagerHooks = this.ColorUtils;
        return resourceManagerHooks != null && resourceManagerHooks.FlutterError(context, i, drawable);
    }

    final ColorStateList ColorUtilsCompanion(Context context, int i) {
        ColorStateList colorStateListIsEnabledMessageCompanion;
        SparseArrayCompat<ColorStateList> sparseArrayCompat;
        synchronized (this) {
            WeakHashMap<Context, SparseArrayCompat<ColorStateList>> weakHashMap = this.WakelockPlusApi;
            ColorStateList colorStateListColorUtilsCompanion = null;
            colorStateListIsEnabledMessageCompanion = (weakHashMap == null || (sparseArrayCompat = weakHashMap.get(context)) == null) ? null : sparseArrayCompat.IsEnabledMessageCompanion(i);
            if (colorStateListIsEnabledMessageCompanion == null) {
                ResourceManagerHooks resourceManagerHooks = this.ColorUtils;
                if (resourceManagerHooks != null) {
                    colorStateListColorUtilsCompanion = resourceManagerHooks.ColorUtilsCompanion(context, i);
                }
                if (colorStateListColorUtilsCompanion != null) {
                    if (this.WakelockPlusApi == null) {
                        this.WakelockPlusApi = new WeakHashMap<>();
                    }
                    SparseArrayCompat<ColorStateList> sparseArrayCompat2 = this.WakelockPlusApi.get(context);
                    if (sparseArrayCompat2 == null) {
                        sparseArrayCompat2 = new SparseArrayCompat<>();
                        this.WakelockPlusApi.put(context, sparseArrayCompat2);
                    }
                    sparseArrayCompat2.IsEnabledMessageCompanion(i, colorStateListColorUtilsCompanion);
                }
                colorStateListIsEnabledMessageCompanion = colorStateListColorUtilsCompanion;
            }
        }
        return colorStateListIsEnabledMessageCompanion;
    }

    static class ColorFilterLruCache extends LruCache<Integer, PorterDuffColorFilter> {
        public ColorFilterLruCache() {
            super(6);
        }

        static int FlutterError(int i, PorterDuff.Mode mode) {
            return ((i + 31) * 31) + mode.hashCode();
        }
    }

    static void FlutterError(Drawable drawable, TintInfo tintInfo, int[] iArr) {
        int[] state = drawable.getState();
        if (drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            if (tintInfo.ColorUtils || tintInfo.FlutterError) {
                PorterDuffColorFilter porterDuffColorFilterFlutterError = null;
                ColorStateList colorStateList = tintInfo.ColorUtils ? tintInfo.IsEnabledMessage : null;
                PorterDuff.Mode mode = tintInfo.FlutterError ? tintInfo.ColorUtilsCompanion : IsEnabledMessageCompanion;
                if (colorStateList != null && mode != null) {
                    porterDuffColorFilterFlutterError = FlutterError(colorStateList.getColorForState(iArr, 0), mode);
                }
                drawable.setColorFilter(porterDuffColorFilterFlutterError);
            } else {
                drawable.clearColorFilter();
            }
            if (Build.VERSION.SDK_INT <= 23) {
                drawable.invalidateSelf();
            }
        }
    }

    static class VdcInflateDelegate implements InflateDelegate {
        VdcInflateDelegate() {
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.InflateDelegate
        public final Drawable FlutterError(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return VectorDrawableCompat.IsEnabledMessage(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    static class AvdcInflateDelegate implements InflateDelegate {
        AvdcInflateDelegate() {
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.InflateDelegate
        public final Drawable FlutterError(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return AnimatedVectorDrawableCompat.FlutterError(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    static class AsldcInflateDelegate implements InflateDelegate {
        AsldcInflateDelegate() {
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.InflateDelegate
        public final Drawable FlutterError(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return AnimatedStateListDrawableCompat.FlutterError(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    static class DrawableDelegate implements InflateDelegate {
        DrawableDelegate() {
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.InflateDelegate
        public final Drawable FlutterError(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute == null) {
                return null;
            }
            try {
                Drawable drawable = (Drawable) DrawableDelegate.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                Compatibility.Api21Impl.IsEnabledMessage(drawable, context.getResources(), xmlPullParser, attributeSet, theme);
                return drawable;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public static PorterDuffColorFilter FlutterError(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (ResourceManagerInternal.class) {
            ColorFilterLruCache colorFilterLruCache = IsEnabledMessage;
            porterDuffColorFilter = colorFilterLruCache.get(Integer.valueOf(ColorFilterLruCache.FlutterError(i, mode)));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
                colorFilterLruCache.put(Integer.valueOf(ColorFilterLruCache.FlutterError(i, mode)), porterDuffColorFilter);
            }
        }
        return porterDuffColorFilter;
    }
}
