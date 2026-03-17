package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.ResourceManagerInternal;
import androidx.collection.LongSparseArray;
import androidx.core.graphics.ColorUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class AppCompatDrawableManager {
    private static final PorterDuff.Mode ColorUtils = PorterDuff.Mode.SRC_IN;
    private static AppCompatDrawableManager FlutterError;
    private ResourceManagerInternal IsEnabledMessageCompanion;

    public static void ColorUtilsCompanion() {
        synchronized (AppCompatDrawableManager.class) {
            if (FlutterError == null) {
                AppCompatDrawableManager appCompatDrawableManager = new AppCompatDrawableManager();
                FlutterError = appCompatDrawableManager;
                appCompatDrawableManager.IsEnabledMessageCompanion = ResourceManagerInternal.ColorUtils();
                ResourceManagerInternal resourceManagerInternal = FlutterError.IsEnabledMessageCompanion;
                AnonymousClass1 anonymousClass1 = new ResourceManagerInternal.ResourceManagerHooks() { // from class: androidx.appcompat.widget.AppCompatDrawableManager.1
                    private final int[] IsEnabledMessage = {R.drawable.ITrustedWebActivityCallback_Parcel, R.drawable.ITrustedWebActivityServiceDefault, R.drawable.IsEnabledMessage};
                    private final int[] FlutterError = {R.drawable.WakelockPlusApiCompanionExternalSyntheticLambda1, R.drawable.ICustomTabsServiceStub, R.drawable._BOUNDARY, R.drawable._CREATION, R.drawable.CoroutineDebuggingKt, R.drawable.ICustomTabsCallbackDefault, R.drawable.ICustomTabsCallback};
                    private final int[] ColorUtils = {R.drawable.ITrustedWebActivityCallbackStubProxy, R.drawable.ITrustedWebActivityService, R.drawable.WakelockPlusApiCodec, R.drawable.IPostMessageServiceStubProxy, R.drawable.IPostMessageService_Parcel, R.drawable.ITrustedWebActivityCallback, R.drawable.IPostMessageServiceStub};
                    private final int[] ColorUtilsCompanion = {R.drawable.ICustomTabsCallback_Parcel, R.drawable.ToggleMessageCompanion, R.drawable.ICustomTabsService};
                    private final int[] WakelockPlusApiCompanion = {R.drawable.ITrustedWebActivityCallbackDefault, R.drawable.ITrustedWebActivityCallbackStub};
                    private final int[] IsEnabledMessageCompanion = {R.drawable.ColorUtilsCompanion, R.drawable.ToggleMessage, R.drawable.FlutterError, R.drawable.WakelockPlusApiCompanion};

                    AnonymousClass1() {
                    }

                    private ColorStateList FlutterError(Context context) {
                        return IsEnabledMessageCompanion(context, ThemeUtils.ColorUtils(context, R.attr.IEngagementSignalsCallbackStubProxy));
                    }

                    private ColorStateList ColorUtils(Context context) {
                        return IsEnabledMessageCompanion(context, 0);
                    }

                    private ColorStateList IsEnabledMessageCompanion(Context context) {
                        return IsEnabledMessageCompanion(context, ThemeUtils.ColorUtils(context, R.attr.IEngagementSignalsCallbackStub));
                    }

                    private ColorStateList IsEnabledMessageCompanion(Context context, int i) {
                        int iColorUtils = ThemeUtils.ColorUtils(context, R.attr.IPostMessageServiceStub);
                        return new ColorStateList(new int[][]{ThemeUtils.IsEnabledMessage, ThemeUtils.Messages_gKt, ThemeUtils.FlutterError, ThemeUtils.IsEnabledMessageCompanion}, new int[]{ThemeUtils.FlutterError(context, R.attr.IEngagementSignalsCallbackStubProxy), ColorUtils.ColorUtilsCompanion(iColorUtils, i), ColorUtils.ColorUtilsCompanion(iColorUtils, i), i});
                    }

                    private ColorStateList ColorUtilsCompanion(Context context) {
                        int[][] iArr = new int[3][];
                        int[] iArr2 = new int[3];
                        ColorStateList colorStateListIsEnabledMessageCompanion = ThemeUtils.IsEnabledMessageCompanion(context, R.attr.ITrustedWebActivityCallbackStubProxy);
                        if (colorStateListIsEnabledMessageCompanion != null && colorStateListIsEnabledMessageCompanion.isStateful()) {
                            int[] iArr3 = ThemeUtils.IsEnabledMessage;
                            iArr[0] = iArr3;
                            iArr2[0] = colorStateListIsEnabledMessageCompanion.getColorForState(iArr3, 0);
                            iArr[1] = ThemeUtils.ColorUtils;
                            iArr2[1] = ThemeUtils.ColorUtils(context, R.attr.IPostMessageServiceStubProxy);
                            iArr[2] = ThemeUtils.IsEnabledMessageCompanion;
                            iArr2[2] = colorStateListIsEnabledMessageCompanion.getDefaultColor();
                        } else {
                            iArr[0] = ThemeUtils.IsEnabledMessage;
                            iArr2[0] = ThemeUtils.FlutterError(context, R.attr.ITrustedWebActivityCallbackStubProxy);
                            iArr[1] = ThemeUtils.ColorUtils;
                            iArr2[1] = ThemeUtils.ColorUtils(context, R.attr.IPostMessageServiceStubProxy);
                            iArr[2] = ThemeUtils.IsEnabledMessageCompanion;
                            iArr2[2] = ThemeUtils.ColorUtils(context, R.attr.ITrustedWebActivityCallbackStubProxy);
                        }
                        return new ColorStateList(iArr, iArr2);
                    }

                    @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
                    public Drawable ColorUtils(ResourceManagerInternal resourceManagerInternal2, Context context, int i) {
                        if (i == R.drawable.WakelockPlusApi) {
                            return new LayerDrawable(new Drawable[]{resourceManagerInternal2.IsEnabledMessageCompanion(context, R.drawable.ToggleMessageCompanion), resourceManagerInternal2.IsEnabledMessageCompanion(context, R.drawable.WakelockPlusApiCodec)});
                        }
                        if (i == R.drawable.ICustomTabsCallbackStubProxy) {
                            return ColorUtilsCompanion(resourceManagerInternal2, context, R.dimen.ToggleMessage);
                        }
                        if (i == R.drawable.ICustomTabsCallbackStub) {
                            return ColorUtilsCompanion(resourceManagerInternal2, context, R.dimen.WakelockPlusApi);
                        }
                        if (i == R.drawable.IEngagementSignalsCallbackDefault) {
                            return ColorUtilsCompanion(resourceManagerInternal2, context, R.dimen.WakelockPlusApiCodec);
                        }
                        return null;
                    }

                    private LayerDrawable ColorUtilsCompanion(ResourceManagerInternal resourceManagerInternal2, Context context, int i) {
                        BitmapDrawable bitmapDrawable;
                        BitmapDrawable bitmapDrawable2;
                        BitmapDrawable bitmapDrawable3;
                        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
                        Drawable drawableIsEnabledMessageCompanion = resourceManagerInternal2.IsEnabledMessageCompanion(context, R.drawable.IPostMessageService);
                        Drawable drawableIsEnabledMessageCompanion2 = resourceManagerInternal2.IsEnabledMessageCompanion(context, R.drawable.IEngagementSignalsCallback_Parcel);
                        if ((drawableIsEnabledMessageCompanion instanceof BitmapDrawable) && drawableIsEnabledMessageCompanion.getIntrinsicWidth() == dimensionPixelSize && drawableIsEnabledMessageCompanion.getIntrinsicHeight() == dimensionPixelSize) {
                            bitmapDrawable = (BitmapDrawable) drawableIsEnabledMessageCompanion;
                            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
                        } else {
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(bitmapCreateBitmap);
                            drawableIsEnabledMessageCompanion.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                            drawableIsEnabledMessageCompanion.draw(canvas);
                            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
                        }
                        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
                        if ((drawableIsEnabledMessageCompanion2 instanceof BitmapDrawable) && drawableIsEnabledMessageCompanion2.getIntrinsicWidth() == dimensionPixelSize && drawableIsEnabledMessageCompanion2.getIntrinsicHeight() == dimensionPixelSize) {
                            bitmapDrawable3 = (BitmapDrawable) drawableIsEnabledMessageCompanion2;
                        } else {
                            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                            drawableIsEnabledMessageCompanion2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                            drawableIsEnabledMessageCompanion2.draw(canvas2);
                            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
                        }
                        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
                        layerDrawable.setId(0, android.R.id.background);
                        layerDrawable.setId(1, android.R.id.secondaryProgress);
                        layerDrawable.setId(2, android.R.id.progress);
                        return layerDrawable;
                    }

                    private void FlutterError(Drawable drawable, int i, PorterDuff.Mode mode) {
                        Drawable drawableMutate = drawable.mutate();
                        if (mode == null) {
                            mode = AppCompatDrawableManager.ColorUtils;
                        }
                        drawableMutate.setColorFilter(AppCompatDrawableManager.IsEnabledMessageCompanion(i, mode));
                    }

                    @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
                    public boolean IsEnabledMessage(Context context, int i, Drawable drawable) {
                        if (i == R.drawable.ICustomTabsServiceStubProxy) {
                            LayerDrawable layerDrawable = (LayerDrawable) drawable;
                            FlutterError(layerDrawable.findDrawableByLayerId(android.R.id.background), ThemeUtils.ColorUtils(context, R.attr.ITrustedWebActivityCallbackDefault), AppCompatDrawableManager.ColorUtils);
                            FlutterError(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), ThemeUtils.ColorUtils(context, R.attr.ITrustedWebActivityCallbackDefault), AppCompatDrawableManager.ColorUtils);
                            FlutterError(layerDrawable.findDrawableByLayerId(android.R.id.progress), ThemeUtils.ColorUtils(context, R.attr.IPostMessageServiceStubProxy), AppCompatDrawableManager.ColorUtils);
                            return true;
                        }
                        if (i != R.drawable.ICustomTabsCallbackStubProxy && i != R.drawable.ICustomTabsCallbackStub && i != R.drawable.IEngagementSignalsCallbackDefault) {
                            return false;
                        }
                        LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                        FlutterError(layerDrawable2.findDrawableByLayerId(android.R.id.background), ThemeUtils.FlutterError(context, R.attr.ITrustedWebActivityCallbackDefault), AppCompatDrawableManager.ColorUtils);
                        FlutterError(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), ThemeUtils.ColorUtils(context, R.attr.IPostMessageServiceStubProxy), AppCompatDrawableManager.ColorUtils);
                        FlutterError(layerDrawable2.findDrawableByLayerId(android.R.id.progress), ThemeUtils.ColorUtils(context, R.attr.IPostMessageServiceStubProxy), AppCompatDrawableManager.ColorUtils);
                        return true;
                    }

                    private boolean IsEnabledMessage(int[] iArr, int i) {
                        for (int i2 : iArr) {
                            if (i2 == i) {
                                return true;
                            }
                        }
                        return false;
                    }

                    @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
                    public ColorStateList ColorUtilsCompanion(Context context, int i) {
                        if (i == R.drawable.ArtificialStackFrames) {
                            return AppCompatResources.IsEnabledMessage(context, R.color.IsEnabledMessage);
                        }
                        if (i == R.drawable.IEngagementSignalsCallbackStubProxy) {
                            return AppCompatResources.IsEnabledMessage(context, R.color.WakelockPlusApiCompanion);
                        }
                        if (i == R.drawable.IEngagementSignalsCallbackStub) {
                            return ColorUtilsCompanion(context);
                        }
                        if (i == R.drawable.Messages_gKt) {
                            return FlutterError(context);
                        }
                        if (i == R.drawable.ColorUtils) {
                            return ColorUtils(context);
                        }
                        if (i == R.drawable.IsEnabledMessageCompanion) {
                            return IsEnabledMessageCompanion(context);
                        }
                        if (i == R.drawable.IEngagementSignalsCallback || i == R.drawable.IPostMessageServiceDefault) {
                            return AppCompatResources.IsEnabledMessage(context, R.color.ToggleMessage);
                        }
                        if (IsEnabledMessage(this.FlutterError, i)) {
                            return ThemeUtils.IsEnabledMessageCompanion(context, R.attr.ITrustedWebActivityCallbackDefault);
                        }
                        if (IsEnabledMessage(this.WakelockPlusApiCompanion, i)) {
                            return AppCompatResources.IsEnabledMessage(context, R.color.FlutterError);
                        }
                        if (IsEnabledMessage(this.IsEnabledMessageCompanion, i)) {
                            return AppCompatResources.IsEnabledMessage(context, R.color.IsEnabledMessageCompanion);
                        }
                        if (i == R.drawable.ICustomTabsService_Parcel) {
                            return AppCompatResources.IsEnabledMessage(context, R.color.Messages_gKt);
                        }
                        return null;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:49:0x004b  */
                    /* JADX WARN: Removed duplicated region for block: B:53:0x0060 A[RETURN] */
                    @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public boolean FlutterError(android.content.Context r7, int r8, android.graphics.drawable.Drawable r9) {
                        /*
                            r6 = this;
                            android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.AppCompatDrawableManager.ColorUtils()
                            int[] r1 = r6.IsEnabledMessage
                            boolean r1 = r6.IsEnabledMessage(r1, r8)
                            r2 = 0
                            r3 = -1
                            r4 = 1
                            if (r1 == 0) goto L12
                            int r8 = androidx.appcompat.R.attr.ITrustedWebActivityCallbackDefault
                            goto L1c
                        L12:
                            int[] r1 = r6.ColorUtils
                            boolean r1 = r6.IsEnabledMessage(r1, r8)
                            if (r1 == 0) goto L1e
                            int r8 = androidx.appcompat.R.attr.IPostMessageServiceStubProxy
                        L1c:
                            r1 = r4
                            goto L40
                        L1e:
                            int[] r1 = r6.ColorUtilsCompanion
                            boolean r1 = r6.IsEnabledMessage(r1, r8)
                            if (r1 == 0) goto L29
                            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
                            goto L43
                        L29:
                            int r1 = androidx.appcompat.R.drawable.ICustomTabsServiceDefault
                            if (r8 != r1) goto L3a
                            r8 = 1109603123(0x42233333, float:40.8)
                            int r8 = java.lang.Math.round(r8)
                            r1 = 16842800(0x1010030, float:2.3693693E-38)
                            r5 = r1
                        L38:
                            r1 = r4
                            goto L49
                        L3a:
                            int r1 = androidx.appcompat.R.drawable.WakelockPlusApiCompanioncodec2
                            if (r8 == r1) goto L43
                            r8 = r2
                            r1 = r8
                        L40:
                            r5 = r8
                            r8 = r3
                            goto L49
                        L43:
                            r1 = 16842801(0x1010031, float:2.3693695E-38)
                            r5 = r1
                            r8 = r3
                            goto L38
                        L49:
                            if (r1 == 0) goto L60
                            android.graphics.drawable.Drawable r9 = r9.mutate()
                            int r7 = androidx.appcompat.widget.ThemeUtils.ColorUtils(r7, r5)
                            android.graphics.PorterDuffColorFilter r7 = androidx.appcompat.widget.AppCompatDrawableManager.IsEnabledMessageCompanion(r7, r0)
                            r9.setColorFilter(r7)
                            if (r8 == r3) goto L5f
                            r9.setAlpha(r8)
                        L5f:
                            return r4
                        L60:
                            return r2
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatDrawableManager.AnonymousClass1.FlutterError(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
                    }

                    @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
                    public PorterDuff.Mode FlutterError(int i) {
                        if (i == R.drawable.IEngagementSignalsCallbackStub) {
                            return PorterDuff.Mode.MULTIPLY;
                        }
                        return null;
                    }
                };
                synchronized (resourceManagerInternal) {
                    resourceManagerInternal.ColorUtils = anonymousClass1;
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatDrawableManager$1 */
    class AnonymousClass1 implements ResourceManagerInternal.ResourceManagerHooks {
        private final int[] IsEnabledMessage = {R.drawable.ITrustedWebActivityCallback_Parcel, R.drawable.ITrustedWebActivityServiceDefault, R.drawable.IsEnabledMessage};
        private final int[] FlutterError = {R.drawable.WakelockPlusApiCompanionExternalSyntheticLambda1, R.drawable.ICustomTabsServiceStub, R.drawable._BOUNDARY, R.drawable._CREATION, R.drawable.CoroutineDebuggingKt, R.drawable.ICustomTabsCallbackDefault, R.drawable.ICustomTabsCallback};
        private final int[] ColorUtils = {R.drawable.ITrustedWebActivityCallbackStubProxy, R.drawable.ITrustedWebActivityService, R.drawable.WakelockPlusApiCodec, R.drawable.IPostMessageServiceStubProxy, R.drawable.IPostMessageService_Parcel, R.drawable.ITrustedWebActivityCallback, R.drawable.IPostMessageServiceStub};
        private final int[] ColorUtilsCompanion = {R.drawable.ICustomTabsCallback_Parcel, R.drawable.ToggleMessageCompanion, R.drawable.ICustomTabsService};
        private final int[] WakelockPlusApiCompanion = {R.drawable.ITrustedWebActivityCallbackDefault, R.drawable.ITrustedWebActivityCallbackStub};
        private final int[] IsEnabledMessageCompanion = {R.drawable.ColorUtilsCompanion, R.drawable.ToggleMessage, R.drawable.FlutterError, R.drawable.WakelockPlusApiCompanion};

        AnonymousClass1() {
        }

        private ColorStateList FlutterError(Context context) {
            return IsEnabledMessageCompanion(context, ThemeUtils.ColorUtils(context, R.attr.IEngagementSignalsCallbackStubProxy));
        }

        private ColorStateList ColorUtils(Context context) {
            return IsEnabledMessageCompanion(context, 0);
        }

        private ColorStateList IsEnabledMessageCompanion(Context context) {
            return IsEnabledMessageCompanion(context, ThemeUtils.ColorUtils(context, R.attr.IEngagementSignalsCallbackStub));
        }

        private ColorStateList IsEnabledMessageCompanion(Context context, int i) {
            int iColorUtils = ThemeUtils.ColorUtils(context, R.attr.IPostMessageServiceStub);
            return new ColorStateList(new int[][]{ThemeUtils.IsEnabledMessage, ThemeUtils.Messages_gKt, ThemeUtils.FlutterError, ThemeUtils.IsEnabledMessageCompanion}, new int[]{ThemeUtils.FlutterError(context, R.attr.IEngagementSignalsCallbackStubProxy), ColorUtils.ColorUtilsCompanion(iColorUtils, i), ColorUtils.ColorUtilsCompanion(iColorUtils, i), i});
        }

        private ColorStateList ColorUtilsCompanion(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListIsEnabledMessageCompanion = ThemeUtils.IsEnabledMessageCompanion(context, R.attr.ITrustedWebActivityCallbackStubProxy);
            if (colorStateListIsEnabledMessageCompanion != null && colorStateListIsEnabledMessageCompanion.isStateful()) {
                int[] iArr3 = ThemeUtils.IsEnabledMessage;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListIsEnabledMessageCompanion.getColorForState(iArr3, 0);
                iArr[1] = ThemeUtils.ColorUtils;
                iArr2[1] = ThemeUtils.ColorUtils(context, R.attr.IPostMessageServiceStubProxy);
                iArr[2] = ThemeUtils.IsEnabledMessageCompanion;
                iArr2[2] = colorStateListIsEnabledMessageCompanion.getDefaultColor();
            } else {
                iArr[0] = ThemeUtils.IsEnabledMessage;
                iArr2[0] = ThemeUtils.FlutterError(context, R.attr.ITrustedWebActivityCallbackStubProxy);
                iArr[1] = ThemeUtils.ColorUtils;
                iArr2[1] = ThemeUtils.ColorUtils(context, R.attr.IPostMessageServiceStubProxy);
                iArr[2] = ThemeUtils.IsEnabledMessageCompanion;
                iArr2[2] = ThemeUtils.ColorUtils(context, R.attr.ITrustedWebActivityCallbackStubProxy);
            }
            return new ColorStateList(iArr, iArr2);
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
        public Drawable ColorUtils(ResourceManagerInternal resourceManagerInternal2, Context context, int i) {
            if (i == R.drawable.WakelockPlusApi) {
                return new LayerDrawable(new Drawable[]{resourceManagerInternal2.IsEnabledMessageCompanion(context, R.drawable.ToggleMessageCompanion), resourceManagerInternal2.IsEnabledMessageCompanion(context, R.drawable.WakelockPlusApiCodec)});
            }
            if (i == R.drawable.ICustomTabsCallbackStubProxy) {
                return ColorUtilsCompanion(resourceManagerInternal2, context, R.dimen.ToggleMessage);
            }
            if (i == R.drawable.ICustomTabsCallbackStub) {
                return ColorUtilsCompanion(resourceManagerInternal2, context, R.dimen.WakelockPlusApi);
            }
            if (i == R.drawable.IEngagementSignalsCallbackDefault) {
                return ColorUtilsCompanion(resourceManagerInternal2, context, R.dimen.WakelockPlusApiCodec);
            }
            return null;
        }

        private LayerDrawable ColorUtilsCompanion(ResourceManagerInternal resourceManagerInternal2, Context context, int i) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
            Drawable drawableIsEnabledMessageCompanion = resourceManagerInternal2.IsEnabledMessageCompanion(context, R.drawable.IPostMessageService);
            Drawable drawableIsEnabledMessageCompanion2 = resourceManagerInternal2.IsEnabledMessageCompanion(context, R.drawable.IEngagementSignalsCallback_Parcel);
            if ((drawableIsEnabledMessageCompanion instanceof BitmapDrawable) && drawableIsEnabledMessageCompanion.getIntrinsicWidth() == dimensionPixelSize && drawableIsEnabledMessageCompanion.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableIsEnabledMessageCompanion;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableIsEnabledMessageCompanion.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableIsEnabledMessageCompanion.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableIsEnabledMessageCompanion2 instanceof BitmapDrawable) && drawableIsEnabledMessageCompanion2.getIntrinsicWidth() == dimensionPixelSize && drawableIsEnabledMessageCompanion2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableIsEnabledMessageCompanion2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableIsEnabledMessageCompanion2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableIsEnabledMessageCompanion2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, android.R.id.background);
            layerDrawable.setId(1, android.R.id.secondaryProgress);
            layerDrawable.setId(2, android.R.id.progress);
            return layerDrawable;
        }

        private void FlutterError(Drawable drawable, int i, PorterDuff.Mode mode) {
            Drawable drawableMutate = drawable.mutate();
            if (mode == null) {
                mode = AppCompatDrawableManager.ColorUtils;
            }
            drawableMutate.setColorFilter(AppCompatDrawableManager.IsEnabledMessageCompanion(i, mode));
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
        public boolean IsEnabledMessage(Context context, int i, Drawable drawable) {
            if (i == R.drawable.ICustomTabsServiceStubProxy) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                FlutterError(layerDrawable.findDrawableByLayerId(android.R.id.background), ThemeUtils.ColorUtils(context, R.attr.ITrustedWebActivityCallbackDefault), AppCompatDrawableManager.ColorUtils);
                FlutterError(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), ThemeUtils.ColorUtils(context, R.attr.ITrustedWebActivityCallbackDefault), AppCompatDrawableManager.ColorUtils);
                FlutterError(layerDrawable.findDrawableByLayerId(android.R.id.progress), ThemeUtils.ColorUtils(context, R.attr.IPostMessageServiceStubProxy), AppCompatDrawableManager.ColorUtils);
                return true;
            }
            if (i != R.drawable.ICustomTabsCallbackStubProxy && i != R.drawable.ICustomTabsCallbackStub && i != R.drawable.IEngagementSignalsCallbackDefault) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            FlutterError(layerDrawable2.findDrawableByLayerId(android.R.id.background), ThemeUtils.FlutterError(context, R.attr.ITrustedWebActivityCallbackDefault), AppCompatDrawableManager.ColorUtils);
            FlutterError(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), ThemeUtils.ColorUtils(context, R.attr.IPostMessageServiceStubProxy), AppCompatDrawableManager.ColorUtils);
            FlutterError(layerDrawable2.findDrawableByLayerId(android.R.id.progress), ThemeUtils.ColorUtils(context, R.attr.IPostMessageServiceStubProxy), AppCompatDrawableManager.ColorUtils);
            return true;
        }

        private boolean IsEnabledMessage(int[] iArr, int i) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
        public ColorStateList ColorUtilsCompanion(Context context, int i) {
            if (i == R.drawable.ArtificialStackFrames) {
                return AppCompatResources.IsEnabledMessage(context, R.color.IsEnabledMessage);
            }
            if (i == R.drawable.IEngagementSignalsCallbackStubProxy) {
                return AppCompatResources.IsEnabledMessage(context, R.color.WakelockPlusApiCompanion);
            }
            if (i == R.drawable.IEngagementSignalsCallbackStub) {
                return ColorUtilsCompanion(context);
            }
            if (i == R.drawable.Messages_gKt) {
                return FlutterError(context);
            }
            if (i == R.drawable.ColorUtils) {
                return ColorUtils(context);
            }
            if (i == R.drawable.IsEnabledMessageCompanion) {
                return IsEnabledMessageCompanion(context);
            }
            if (i == R.drawable.IEngagementSignalsCallback || i == R.drawable.IPostMessageServiceDefault) {
                return AppCompatResources.IsEnabledMessage(context, R.color.ToggleMessage);
            }
            if (IsEnabledMessage(this.FlutterError, i)) {
                return ThemeUtils.IsEnabledMessageCompanion(context, R.attr.ITrustedWebActivityCallbackDefault);
            }
            if (IsEnabledMessage(this.WakelockPlusApiCompanion, i)) {
                return AppCompatResources.IsEnabledMessage(context, R.color.FlutterError);
            }
            if (IsEnabledMessage(this.IsEnabledMessageCompanion, i)) {
                return AppCompatResources.IsEnabledMessage(context, R.color.IsEnabledMessageCompanion);
            }
            if (i == R.drawable.ICustomTabsService_Parcel) {
                return AppCompatResources.IsEnabledMessage(context, R.color.Messages_gKt);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
        public boolean FlutterError(Context v, int v2, Drawable v3) {
            /*
                this = this;
                android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.AppCompatDrawableManager.ColorUtils()
                int[] r1 = r6.IsEnabledMessage
                boolean r1 = r6.IsEnabledMessage(r1, r8)
                r2 = 0
                r3 = -1
                r4 = 1
                if (r1 == 0) goto L12
                int r8 = androidx.appcompat.R.attr.ITrustedWebActivityCallbackDefault
                goto L1c
            L12:
                int[] r1 = r6.ColorUtils
                boolean r1 = r6.IsEnabledMessage(r1, r8)
                if (r1 == 0) goto L1e
                int r8 = androidx.appcompat.R.attr.IPostMessageServiceStubProxy
            L1c:
                r1 = r4
                goto L40
            L1e:
                int[] r1 = r6.ColorUtilsCompanion
                boolean r1 = r6.IsEnabledMessage(r1, r8)
                if (r1 == 0) goto L29
                android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
                goto L43
            L29:
                int r1 = androidx.appcompat.R.drawable.ICustomTabsServiceDefault
                if (r8 != r1) goto L3a
                r8 = 1109603123(0x42233333, float:40.8)
                int r8 = java.lang.Math.round(r8)
                r1 = 16842800(0x1010030, float:2.3693693E-38)
                r5 = r1
            L38:
                r1 = r4
                goto L49
            L3a:
                int r1 = androidx.appcompat.R.drawable.WakelockPlusApiCompanioncodec2
                if (r8 == r1) goto L43
                r8 = r2
                r1 = r8
            L40:
                r5 = r8
                r8 = r3
                goto L49
            L43:
                r1 = 16842801(0x1010031, float:2.3693695E-38)
                r5 = r1
                r8 = r3
                goto L38
            L49:
                if (r1 == 0) goto L60
                android.graphics.drawable.Drawable r9 = r9.mutate()
                int r7 = androidx.appcompat.widget.ThemeUtils.ColorUtils(r7, r5)
                android.graphics.PorterDuffColorFilter r7 = androidx.appcompat.widget.AppCompatDrawableManager.IsEnabledMessageCompanion(r7, r0)
                r9.setColorFilter(r7)
                if (r8 == r3) goto L5f
                r9.setAlpha(r8)
            L5f:
                return r4
            L60:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatDrawableManager.AnonymousClass1.FlutterError(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
        public PorterDuff.Mode FlutterError(int i) {
            if (i == R.drawable.IEngagementSignalsCallbackStub) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }
    }

    public static AppCompatDrawableManager IsEnabledMessage() {
        AppCompatDrawableManager appCompatDrawableManager;
        synchronized (AppCompatDrawableManager.class) {
            if (FlutterError == null) {
                ColorUtilsCompanion();
            }
            appCompatDrawableManager = FlutterError;
        }
        return appCompatDrawableManager;
    }

    public final Drawable IsEnabledMessageCompanion(Context context, int i) {
        Drawable drawableIsEnabledMessageCompanion;
        synchronized (this) {
            drawableIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(context, i);
        }
        return drawableIsEnabledMessageCompanion;
    }

    final Drawable FlutterError(Context context, int i, boolean z) {
        Drawable drawableIsEnabledMessage;
        synchronized (this) {
            drawableIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(context, i, z);
        }
        return drawableIsEnabledMessage;
    }

    public final void FlutterError(Context context) {
        synchronized (this) {
            ResourceManagerInternal resourceManagerInternal = this.IsEnabledMessageCompanion;
            synchronized (resourceManagerInternal) {
                LongSparseArray<WeakReference<Drawable.ConstantState>> longSparseArray = resourceManagerInternal.FlutterError.get(context);
                if (longSparseArray != null) {
                    longSparseArray.FlutterError();
                }
            }
        }
    }

    final ColorStateList ColorUtils(Context context, int i) {
        ColorStateList colorStateListColorUtilsCompanion;
        synchronized (this) {
            colorStateListColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(context, i);
        }
        return colorStateListColorUtilsCompanion;
    }

    static void ColorUtils(Drawable drawable, TintInfo tintInfo, int[] iArr) {
        ResourceManagerInternal.FlutterError(drawable, tintInfo, iArr);
    }

    public static PorterDuffColorFilter IsEnabledMessageCompanion(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterFlutterError;
        synchronized (AppCompatDrawableManager.class) {
            porterDuffColorFilterFlutterError = ResourceManagerInternal.FlutterError(i, mode);
        }
        return porterDuffColorFilterFlutterError;
    }
}
