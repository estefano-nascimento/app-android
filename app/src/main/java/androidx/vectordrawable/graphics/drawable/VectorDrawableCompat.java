package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Xml;
import androidx.collection.ArrayMap;
import androidx.core.content.res.ComplexColorCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.PathParser;
import androidx.core.graphics.drawable.DrawableCompat;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public class VectorDrawableCompat extends VectorDrawableCommon {
    static final PorterDuff.Mode IsEnabledMessage = PorterDuff.Mode.SRC_IN;
    private boolean ColorUtils;
    private Drawable.ConstantState ColorUtilsCompanion;
    private ColorFilter FlutterError;
    private final Rect Messages_gKt;
    private boolean ToggleMessage;
    private PorterDuffColorFilter ToggleMessageCompanion;
    private final float[] WakelockPlusApi;
    private final Matrix WakelockPlusApiCompanion;
    private VectorDrawableCompatState WakelockPlusApiCompanionExternalSyntheticLambda1;

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    VectorDrawableCompat() {
        this.ColorUtils = true;
        this.WakelockPlusApi = new float[9];
        this.WakelockPlusApiCompanion = new Matrix();
        this.Messages_gKt = new Rect();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new VectorDrawableCompatState();
    }

    VectorDrawableCompat(VectorDrawableCompatState vectorDrawableCompatState) {
        this.ColorUtils = true;
        this.WakelockPlusApi = new float[9];
        this.WakelockPlusApiCompanion = new Matrix();
        this.Messages_gKt = new Rect();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = vectorDrawableCompatState;
        this.ToggleMessageCompanion = ColorUtils(this.ToggleMessageCompanion, vectorDrawableCompatState.ToggleMessage, vectorDrawableCompatState.WakelockPlusApiCompanioncodec2);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (this.IsEnabledMessageCompanion != null) {
            this.IsEnabledMessageCompanion.mutate();
            return this;
        }
        if (!this.ToggleMessage && super.mutate() == this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new VectorDrawableCompatState(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            this.ToggleMessage = true;
        }
        return this;
    }

    Object ColorUtils(String str) {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1.WakelockPlusApiCompanionExternalSyntheticLambda1.ToggleMessage.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.IsEnabledMessageCompanion != null && Build.VERSION.SDK_INT >= 24) {
            return new VectorDrawableDelegateState(this.IsEnabledMessageCompanion.getConstantState());
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.ToggleMessageCompanion = getChangingConfigurations();
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.IsEnabledMessageCompanion != null) {
            this.IsEnabledMessageCompanion.draw(canvas);
            return;
        }
        copyBounds(this.Messages_gKt);
        if (this.Messages_gKt.width() <= 0 || this.Messages_gKt.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.FlutterError;
        if (colorFilter == null) {
            colorFilter = this.ToggleMessageCompanion;
        }
        canvas.getMatrix(this.WakelockPlusApiCompanion);
        this.WakelockPlusApiCompanion.getValues(this.WakelockPlusApi);
        float fAbs = Math.abs(this.WakelockPlusApi[0]);
        float fAbs2 = Math.abs(this.WakelockPlusApi[4]);
        float fAbs3 = Math.abs(this.WakelockPlusApi[1]);
        float fAbs4 = Math.abs(this.WakelockPlusApi[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iMin = Math.min(2048, (int) (this.Messages_gKt.width() * fAbs));
        int iMin2 = Math.min(2048, (int) (this.Messages_gKt.height() * fAbs2));
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.Messages_gKt.left, this.Messages_gKt.top);
        if (ColorUtilsCompanion()) {
            canvas.translate(this.Messages_gKt.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.Messages_gKt.offsetTo(0, 0);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(iMin, iMin2);
        if (!this.ColorUtils) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion(iMin, iMin2);
        } else if (!this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError()) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion(iMin, iMin2);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils();
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(canvas, colorFilter, this.Messages_gKt);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        if (this.IsEnabledMessageCompanion != null) {
            return DrawableCompat.ColorUtils(this.IsEnabledMessageCompanion);
        }
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1.WakelockPlusApiCompanionExternalSyntheticLambda1.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.IsEnabledMessageCompanion != null) {
            this.IsEnabledMessageCompanion.setAlpha(i);
        } else if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.WakelockPlusApiCompanionExternalSyntheticLambda1.getRootAlpha() != i) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.WakelockPlusApiCompanionExternalSyntheticLambda1.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.IsEnabledMessageCompanion != null) {
            this.IsEnabledMessageCompanion.setColorFilter(colorFilter);
        } else {
            this.FlutterError = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.IsEnabledMessageCompanion != null ? DrawableCompat.ColorUtilsCompanion(this.IsEnabledMessageCompanion) : this.FlutterError;
    }

    PorterDuffColorFilter ColorUtils(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        if (this.IsEnabledMessageCompanion != null) {
            DrawableCompat.ColorUtils(this.IsEnabledMessageCompanion, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.IsEnabledMessageCompanion != null) {
            DrawableCompat.ColorUtils(this.IsEnabledMessageCompanion, colorStateList);
            return;
        }
        VectorDrawableCompatState vectorDrawableCompatState = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (vectorDrawableCompatState.ToggleMessage != colorStateList) {
            vectorDrawableCompatState.ToggleMessage = colorStateList;
            this.ToggleMessageCompanion = ColorUtils(this.ToggleMessageCompanion, colorStateList, vectorDrawableCompatState.WakelockPlusApiCompanioncodec2);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.IsEnabledMessageCompanion != null) {
            DrawableCompat.FlutterError(this.IsEnabledMessageCompanion, mode);
            return;
        }
        VectorDrawableCompatState vectorDrawableCompatState = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (vectorDrawableCompatState.WakelockPlusApiCompanioncodec2 != mode) {
            vectorDrawableCompatState.WakelockPlusApiCompanioncodec2 = mode;
            this.ToggleMessageCompanion = ColorUtils(this.ToggleMessageCompanion, vectorDrawableCompatState.ToggleMessage, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        VectorDrawableCompatState vectorDrawableCompatState;
        if (this.IsEnabledMessageCompanion != null) {
            return this.IsEnabledMessageCompanion.isStateful();
        }
        return super.isStateful() || ((vectorDrawableCompatState = this.WakelockPlusApiCompanionExternalSyntheticLambda1) != null && (vectorDrawableCompatState.IsEnabledMessageCompanion() || (this.WakelockPlusApiCompanionExternalSyntheticLambda1.ToggleMessage != null && this.WakelockPlusApiCompanionExternalSyntheticLambda1.ToggleMessage.isStateful())));
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z;
        if (this.IsEnabledMessageCompanion != null) {
            return this.IsEnabledMessageCompanion.setState(iArr);
        }
        VectorDrawableCompatState vectorDrawableCompatState = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (vectorDrawableCompatState.ToggleMessage == null || vectorDrawableCompatState.WakelockPlusApiCompanioncodec2 == null) {
            z = false;
        } else {
            this.ToggleMessageCompanion = ColorUtils(this.ToggleMessageCompanion, vectorDrawableCompatState.ToggleMessage, vectorDrawableCompatState.WakelockPlusApiCompanioncodec2);
            invalidateSelf();
            z = true;
        }
        if (!vectorDrawableCompatState.IsEnabledMessageCompanion() || !vectorDrawableCompatState.IsEnabledMessage(iArr)) {
            return z;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.IsEnabledMessageCompanion != null) {
            return this.IsEnabledMessageCompanion.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.IsEnabledMessageCompanion != null) {
            return this.IsEnabledMessageCompanion.getIntrinsicWidth();
        }
        return (int) this.WakelockPlusApiCompanionExternalSyntheticLambda1.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.IsEnabledMessageCompanion != null) {
            return this.IsEnabledMessageCompanion.getIntrinsicHeight();
        }
        return (int) this.WakelockPlusApiCompanionExternalSyntheticLambda1.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        if (this.IsEnabledMessageCompanion == null) {
            return false;
        }
        DrawableCompat.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        if (this.IsEnabledMessageCompanion != null) {
            return DrawableCompat.WakelockPlusApiCompanion(this.IsEnabledMessageCompanion);
        }
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        if (this.IsEnabledMessageCompanion != null) {
            DrawableCompat.FlutterError(this.IsEnabledMessageCompanion, z);
        } else {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion = z;
        }
    }

    public static VectorDrawableCompat IsEnabledMessage(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.IsEnabledMessageCompanion = ResourcesCompat.ColorUtilsCompanion(resources, i, theme);
            vectorDrawableCompat.ColorUtilsCompanion = new VectorDrawableDelegateState(vectorDrawableCompat.IsEnabledMessageCompanion.getConstantState());
            return vectorDrawableCompat;
        }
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
            return IsEnabledMessage(resources, xml, attributeSetAsAttributeSet, theme);
        } catch (IOException | XmlPullParserException unused) {
            return null;
        }
    }

    public static VectorDrawableCompat IsEnabledMessage(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
        vectorDrawableCompat.inflate(resources, xmlPullParser, attributeSet, theme);
        return vectorDrawableCompat;
    }

    static int FlutterError(int i, float f) {
        return (((int) (Color.alpha(i) * f)) << 24) | (16777215 & i);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        if (this.IsEnabledMessageCompanion != null) {
            this.IsEnabledMessageCompanion.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        if (this.IsEnabledMessageCompanion != null) {
            DrawableCompat.ColorUtils(this.IsEnabledMessageCompanion, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        VectorDrawableCompatState vectorDrawableCompatState = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        vectorDrawableCompatState.WakelockPlusApiCompanionExternalSyntheticLambda1 = new VPathRenderer();
        TypedArray typedArrayColorUtils = TypedArrayUtils.ColorUtils(resources, theme, attributeSet, AndroidResources.ArtificialStackFrames);
        IsEnabledMessage(typedArrayColorUtils, xmlPullParser, theme);
        typedArrayColorUtils.recycle();
        vectorDrawableCompatState.ToggleMessageCompanion = getChangingConfigurations();
        vectorDrawableCompatState.IsEnabledMessage = true;
        IsEnabledMessageCompanion(resources, xmlPullParser, attributeSet, theme);
        this.ToggleMessageCompanion = ColorUtils(this.ToggleMessageCompanion, vectorDrawableCompatState.ToggleMessage, vectorDrawableCompatState.WakelockPlusApiCompanioncodec2);
    }

    private static PorterDuff.Mode IsEnabledMessage(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    private void IsEnabledMessage(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        VectorDrawableCompatState vectorDrawableCompatState = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        VPathRenderer vPathRenderer = vectorDrawableCompatState.WakelockPlusApiCompanionExternalSyntheticLambda1;
        vectorDrawableCompatState.WakelockPlusApiCompanioncodec2 = IsEnabledMessage(TypedArrayUtils.ColorUtilsCompanion(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateListColorUtilsCompanion = TypedArrayUtils.ColorUtilsCompanion(typedArray, xmlPullParser, theme, "tint", 1);
        if (colorStateListColorUtilsCompanion != null) {
            vectorDrawableCompatState.ToggleMessage = colorStateListColorUtilsCompanion;
        }
        vectorDrawableCompatState.IsEnabledMessageCompanion = TypedArrayUtils.ColorUtils(typedArray, xmlPullParser, "autoMirrored", 5, vectorDrawableCompatState.IsEnabledMessageCompanion);
        vPathRenderer.WakelockPlusApiCodec = TypedArrayUtils.IsEnabledMessage(typedArray, xmlPullParser, "viewportWidth", 7, vPathRenderer.WakelockPlusApiCodec);
        vPathRenderer.WakelockPlusApi = TypedArrayUtils.IsEnabledMessage(typedArray, xmlPullParser, "viewportHeight", 8, vPathRenderer.WakelockPlusApi);
        if (vPathRenderer.WakelockPlusApiCodec <= 0.0f) {
            StringBuilder sb = new StringBuilder();
            sb.append(typedArray.getPositionDescription());
            sb.append("<vector> tag requires viewportWidth > 0");
            throw new XmlPullParserException(sb.toString());
        }
        if (vPathRenderer.WakelockPlusApi <= 0.0f) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(typedArray.getPositionDescription());
            sb2.append("<vector> tag requires viewportHeight > 0");
            throw new XmlPullParserException(sb2.toString());
        }
        vPathRenderer.IsEnabledMessage = typedArray.getDimension(3, vPathRenderer.IsEnabledMessage);
        vPathRenderer.ColorUtils = typedArray.getDimension(2, vPathRenderer.ColorUtils);
        if (vPathRenderer.IsEnabledMessage <= 0.0f) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(typedArray.getPositionDescription());
            sb3.append("<vector> tag requires width > 0");
            throw new XmlPullParserException(sb3.toString());
        }
        if (vPathRenderer.ColorUtils <= 0.0f) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(typedArray.getPositionDescription());
            sb4.append("<vector> tag requires height > 0");
            throw new XmlPullParserException(sb4.toString());
        }
        vPathRenderer.setAlpha(TypedArrayUtils.IsEnabledMessage(typedArray, xmlPullParser, "alpha", 4, vPathRenderer.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            vPathRenderer.WakelockPlusApiCompanion = string;
            vPathRenderer.ToggleMessage.put(string, vPathRenderer);
        }
    }

    private void IsEnabledMessageCompanion(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        VectorDrawableCompatState vectorDrawableCompatState = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        VPathRenderer vPathRenderer = vectorDrawableCompatState.WakelockPlusApiCompanionExternalSyntheticLambda1;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(vPathRenderer.Messages_gKt);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth();
        boolean z = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth + 1 || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                VGroup vGroup = (VGroup) arrayDeque.peek();
                if ("path".equals(name)) {
                    VFullPath vFullPath = new VFullPath();
                    vFullPath.IsEnabledMessageCompanion(resources, attributeSet, theme, xmlPullParser);
                    vGroup.IsEnabledMessageCompanion.add(vFullPath);
                    if (vFullPath.getPathName() != null) {
                        vPathRenderer.ToggleMessage.put(vFullPath.getPathName(), vFullPath);
                    }
                    vectorDrawableCompatState.ToggleMessageCompanion = vFullPath.WakelockPlusApiCompanionExternalSyntheticLambda0 | vectorDrawableCompatState.ToggleMessageCompanion;
                    z = false;
                } else if ("clip-path".equals(name)) {
                    VClipPath vClipPath = new VClipPath();
                    vClipPath.IsEnabledMessageCompanion(resources, attributeSet, theme, xmlPullParser);
                    vGroup.IsEnabledMessageCompanion.add(vClipPath);
                    if (vClipPath.getPathName() != null) {
                        vPathRenderer.ToggleMessage.put(vClipPath.getPathName(), vClipPath);
                    }
                    vectorDrawableCompatState.ToggleMessageCompanion = vClipPath.WakelockPlusApiCompanionExternalSyntheticLambda0 | vectorDrawableCompatState.ToggleMessageCompanion;
                } else if ("group".equals(name)) {
                    VGroup vGroup2 = new VGroup();
                    vGroup2.IsEnabledMessage(resources, attributeSet, theme, xmlPullParser);
                    vGroup.IsEnabledMessageCompanion.add(vGroup2);
                    arrayDeque.push(vGroup2);
                    if (vGroup2.getGroupName() != null) {
                        vPathRenderer.ToggleMessage.put(vGroup2.getGroupName(), vGroup2);
                    }
                    vectorDrawableCompatState.ToggleMessageCompanion = vGroup2.ColorUtils | vectorDrawableCompatState.ToggleMessageCompanion;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z) {
            throw new XmlPullParserException("no path defined");
        }
    }

    private boolean ColorUtilsCompanion() {
        return isAutoMirrored() && DrawableCompat.IsEnabledMessage(this) == 1;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        if (this.IsEnabledMessageCompanion != null) {
            this.IsEnabledMessageCompanion.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        if (this.IsEnabledMessageCompanion != null) {
            return this.IsEnabledMessageCompanion.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.WakelockPlusApiCompanionExternalSyntheticLambda1.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.IsEnabledMessageCompanion != null) {
            this.IsEnabledMessageCompanion.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        if (this.IsEnabledMessageCompanion != null) {
            this.IsEnabledMessageCompanion.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        if (this.IsEnabledMessageCompanion != null) {
            return this.IsEnabledMessageCompanion.setVisible(z, z2);
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        if (this.IsEnabledMessageCompanion != null) {
            this.IsEnabledMessageCompanion.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    static class VectorDrawableDelegateState extends Drawable.ConstantState {
        private final Drawable.ConstantState FlutterError;

        public VectorDrawableDelegateState(Drawable.ConstantState constantState) {
            this.FlutterError = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.IsEnabledMessageCompanion = (VectorDrawable) this.FlutterError.newDrawable();
            return vectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.IsEnabledMessageCompanion = (VectorDrawable) this.FlutterError.newDrawable(resources);
            return vectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.IsEnabledMessageCompanion = (VectorDrawable) this.FlutterError.newDrawable(resources, theme);
            return vectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.FlutterError.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.FlutterError.getChangingConfigurations();
        }
    }

    static class VectorDrawableCompatState extends Drawable.ConstantState {
        Bitmap ColorUtils;
        boolean ColorUtilsCompanion;
        int FlutterError;
        boolean IsEnabledMessage;
        boolean IsEnabledMessageCompanion;
        Paint Messages_gKt;
        ColorStateList ToggleMessage;
        int ToggleMessageCompanion;
        PorterDuff.Mode WakelockPlusApi;
        ColorStateList WakelockPlusApiCompanion;
        VPathRenderer WakelockPlusApiCompanionExternalSyntheticLambda1;
        PorterDuff.Mode WakelockPlusApiCompanioncodec2;

        public VectorDrawableCompatState(VectorDrawableCompatState vectorDrawableCompatState) {
            this.ToggleMessage = null;
            this.WakelockPlusApiCompanioncodec2 = VectorDrawableCompat.IsEnabledMessage;
            if (vectorDrawableCompatState != null) {
                this.ToggleMessageCompanion = vectorDrawableCompatState.ToggleMessageCompanion;
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new VPathRenderer(vectorDrawableCompatState.WakelockPlusApiCompanionExternalSyntheticLambda1);
                if (vectorDrawableCompatState.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError != null) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError = new Paint(vectorDrawableCompatState.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError);
                }
                if (vectorDrawableCompatState.WakelockPlusApiCompanionExternalSyntheticLambda1.ToggleMessageCompanion != null) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.ToggleMessageCompanion = new Paint(vectorDrawableCompatState.WakelockPlusApiCompanionExternalSyntheticLambda1.ToggleMessageCompanion);
                }
                this.ToggleMessage = vectorDrawableCompatState.ToggleMessage;
                this.WakelockPlusApiCompanioncodec2 = vectorDrawableCompatState.WakelockPlusApiCompanioncodec2;
                this.IsEnabledMessageCompanion = vectorDrawableCompatState.IsEnabledMessageCompanion;
            }
        }

        public void ColorUtils(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.ColorUtils, (Rect) null, rect, IsEnabledMessageCompanion(colorFilter));
        }

        public boolean ColorUtilsCompanion() {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1.getRootAlpha() < 255;
        }

        public Paint IsEnabledMessageCompanion(ColorFilter colorFilter) {
            if (!ColorUtilsCompanion() && colorFilter == null) {
                return null;
            }
            if (this.Messages_gKt == null) {
                Paint paint = new Paint();
                this.Messages_gKt = paint;
                paint.setFilterBitmap(true);
            }
            this.Messages_gKt.setAlpha(this.WakelockPlusApiCompanionExternalSyntheticLambda1.getRootAlpha());
            this.Messages_gKt.setColorFilter(colorFilter);
            return this.Messages_gKt;
        }

        public void IsEnabledMessageCompanion(int i, int i2) {
            this.ColorUtils.eraseColor(0);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(new Canvas(this.ColorUtils), i, i2, (ColorFilter) null);
        }

        public void ColorUtils(int i, int i2) {
            if (this.ColorUtils == null || !IsEnabledMessage(i, i2)) {
                this.ColorUtils = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                this.IsEnabledMessage = true;
            }
        }

        public boolean IsEnabledMessage(int i, int i2) {
            return i == this.ColorUtils.getWidth() && i2 == this.ColorUtils.getHeight();
        }

        public boolean FlutterError() {
            return !this.IsEnabledMessage && this.WakelockPlusApiCompanion == this.ToggleMessage && this.WakelockPlusApi == this.WakelockPlusApiCompanioncodec2 && this.ColorUtilsCompanion == this.IsEnabledMessageCompanion && this.FlutterError == this.WakelockPlusApiCompanionExternalSyntheticLambda1.getRootAlpha();
        }

        public void ColorUtils() {
            this.WakelockPlusApiCompanion = this.ToggleMessage;
            this.WakelockPlusApi = this.WakelockPlusApiCompanioncodec2;
            this.FlutterError = this.WakelockPlusApiCompanionExternalSyntheticLambda1.getRootAlpha();
            this.ColorUtilsCompanion = this.IsEnabledMessageCompanion;
            this.IsEnabledMessage = false;
        }

        public VectorDrawableCompatState() {
            this.ToggleMessage = null;
            this.WakelockPlusApiCompanioncodec2 = VectorDrawableCompat.IsEnabledMessage;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new VPathRenderer();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new VectorDrawableCompat(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new VectorDrawableCompat(this);
        }

        public boolean IsEnabledMessageCompanion() {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage();
        }

        public boolean IsEnabledMessage(int[] iArr) {
            boolean zIsEnabledMessage = this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage(iArr);
            this.IsEnabledMessage |= zIsEnabledMessage;
            return zIsEnabledMessage;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.ToggleMessageCompanion;
        }
    }

    static class VPathRenderer {
        private static final Matrix ArtificialStackFrames = new Matrix();
        float ColorUtils;
        Boolean ColorUtilsCompanion;
        Paint FlutterError;
        private final Path ICustomTabsCallbackDefault;
        float IsEnabledMessage;
        int IsEnabledMessageCompanion;
        final VGroup Messages_gKt;
        final ArrayMap<String, Object> ToggleMessage;
        Paint ToggleMessageCompanion;
        float WakelockPlusApi;
        float WakelockPlusApiCodec;
        String WakelockPlusApiCompanion;
        private final Matrix WakelockPlusApiCompanionExternalSyntheticLambda0;
        private int WakelockPlusApiCompanionExternalSyntheticLambda1;
        private final Path WakelockPlusApiCompanioncodec2;
        private PathMeasure _CREATION;

        private static float FlutterError(float f, float f2, float f3, float f4) {
            return (f * f4) - (f2 * f3);
        }

        public VPathRenderer() {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new Matrix();
            this.IsEnabledMessage = 0.0f;
            this.ColorUtils = 0.0f;
            this.WakelockPlusApiCodec = 0.0f;
            this.WakelockPlusApi = 0.0f;
            this.IsEnabledMessageCompanion = 255;
            this.WakelockPlusApiCompanion = null;
            this.ColorUtilsCompanion = null;
            this.ToggleMessage = new ArrayMap<>();
            this.Messages_gKt = new VGroup();
            this.WakelockPlusApiCompanioncodec2 = new Path();
            this.ICustomTabsCallbackDefault = new Path();
        }

        public void setAlpha(float f) {
            setRootAlpha((int) (f * 255.0f));
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public VPathRenderer(VPathRenderer vPathRenderer) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new Matrix();
            this.IsEnabledMessage = 0.0f;
            this.ColorUtils = 0.0f;
            this.WakelockPlusApiCodec = 0.0f;
            this.WakelockPlusApi = 0.0f;
            this.IsEnabledMessageCompanion = 255;
            this.WakelockPlusApiCompanion = null;
            this.ColorUtilsCompanion = null;
            ArrayMap<String, Object> arrayMap = new ArrayMap<>();
            this.ToggleMessage = arrayMap;
            this.Messages_gKt = new VGroup(vPathRenderer.Messages_gKt, arrayMap);
            this.WakelockPlusApiCompanioncodec2 = new Path(vPathRenderer.WakelockPlusApiCompanioncodec2);
            this.ICustomTabsCallbackDefault = new Path(vPathRenderer.ICustomTabsCallbackDefault);
            this.IsEnabledMessage = vPathRenderer.IsEnabledMessage;
            this.ColorUtils = vPathRenderer.ColorUtils;
            this.WakelockPlusApiCodec = vPathRenderer.WakelockPlusApiCodec;
            this.WakelockPlusApi = vPathRenderer.WakelockPlusApi;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = vPathRenderer.WakelockPlusApiCompanionExternalSyntheticLambda1;
            this.IsEnabledMessageCompanion = vPathRenderer.IsEnabledMessageCompanion;
            this.WakelockPlusApiCompanion = vPathRenderer.WakelockPlusApiCompanion;
            String str = vPathRenderer.WakelockPlusApiCompanion;
            if (str != null) {
                arrayMap.put(str, this);
            }
            this.ColorUtilsCompanion = vPathRenderer.ColorUtilsCompanion;
        }

        private void ColorUtils(VGroup vGroup, Matrix matrix, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            vGroup.FlutterError.set(matrix);
            vGroup.FlutterError.preConcat(vGroup.ColorUtilsCompanion);
            canvas.save();
            for (int i3 = 0; i3 < vGroup.IsEnabledMessageCompanion.size(); i3++) {
                VObject vObject = vGroup.IsEnabledMessageCompanion.get(i3);
                if (vObject instanceof VGroup) {
                    ColorUtils((VGroup) vObject, vGroup.FlutterError, canvas, i, i2, colorFilter);
                } else if (vObject instanceof VPath) {
                    ColorUtilsCompanion(vGroup, (VPath) vObject, canvas, i, i2, colorFilter);
                }
            }
            canvas.restore();
        }

        public void FlutterError(Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            ColorUtils(this.Messages_gKt, ArtificialStackFrames, canvas, i, i2, colorFilter);
        }

        private void ColorUtilsCompanion(VGroup vGroup, VPath vPath, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            float f;
            float f2 = i / this.WakelockPlusApiCodec;
            float f3 = i2 / this.WakelockPlusApi;
            float fMin = Math.min(f2, f3);
            Matrix matrix = vGroup.FlutterError;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.set(matrix);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.postScale(f2, f3);
            float fColorUtils = ColorUtils(matrix);
            if (fColorUtils == 0.0f) {
                return;
            }
            vPath.FlutterError(this.WakelockPlusApiCompanioncodec2);
            Path path = this.WakelockPlusApiCompanioncodec2;
            this.ICustomTabsCallbackDefault.reset();
            if (vPath.IsEnabledMessage()) {
                this.ICustomTabsCallbackDefault.setFillType(vPath.ArtificialStackFrames == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.ICustomTabsCallbackDefault.addPath(path, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                canvas.clipPath(this.ICustomTabsCallbackDefault);
                return;
            }
            VFullPath vFullPath = (VFullPath) vPath;
            if (vFullPath.WakelockPlusApiCompanioncodec2 != 0.0f || vFullPath.WakelockPlusApiCompanion != 1.0f) {
                float f4 = vFullPath.WakelockPlusApiCompanioncodec2;
                float f5 = vFullPath.ToggleMessageCompanion;
                float f6 = vFullPath.WakelockPlusApiCompanion;
                float f7 = vFullPath.ToggleMessageCompanion;
                if (this._CREATION == null) {
                    this._CREATION = new PathMeasure();
                }
                this._CREATION.setPath(this.WakelockPlusApiCompanioncodec2, false);
                float length = this._CREATION.getLength();
                float f8 = ((f4 + f5) % 1.0f) * length;
                float f9 = ((f6 + f7) % 1.0f) * length;
                path.reset();
                if (f8 > f9) {
                    this._CREATION.getSegment(f8, length, path, true);
                    f = 0.0f;
                    this._CREATION.getSegment(0.0f, f9, path, true);
                } else {
                    f = 0.0f;
                    this._CREATION.getSegment(f8, f9, path, true);
                }
                path.rLineTo(f, f);
            }
            this.ICustomTabsCallbackDefault.addPath(path, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            if (vFullPath.ColorUtils.FlutterError()) {
                ComplexColorCompat complexColorCompat = vFullPath.ColorUtils;
                if (this.FlutterError == null) {
                    Paint paint = new Paint(1);
                    this.FlutterError = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.FlutterError;
                if (complexColorCompat.ColorUtilsCompanion()) {
                    Shader shaderColorUtils = complexColorCompat.ColorUtils();
                    shaderColorUtils.setLocalMatrix(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                    paint2.setShader(shaderColorUtils);
                    paint2.setAlpha(Math.round(vFullPath.FlutterError * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(255);
                    paint2.setColor(VectorDrawableCompat.FlutterError(complexColorCompat.IsEnabledMessage(), vFullPath.FlutterError));
                }
                paint2.setColorFilter(colorFilter);
                this.ICustomTabsCallbackDefault.setFillType(vFullPath.ArtificialStackFrames == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.ICustomTabsCallbackDefault, paint2);
            }
            if (vFullPath.IsEnabledMessage.FlutterError()) {
                ComplexColorCompat complexColorCompat2 = vFullPath.IsEnabledMessage;
                if (this.ToggleMessageCompanion == null) {
                    Paint paint3 = new Paint(1);
                    this.ToggleMessageCompanion = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.ToggleMessageCompanion;
                if (vFullPath.Messages_gKt != null) {
                    paint4.setStrokeJoin(vFullPath.Messages_gKt);
                }
                if (vFullPath.ColorUtilsCompanion != null) {
                    paint4.setStrokeCap(vFullPath.ColorUtilsCompanion);
                }
                paint4.setStrokeMiter(vFullPath.ToggleMessage);
                if (complexColorCompat2.ColorUtilsCompanion()) {
                    Shader shaderColorUtils2 = complexColorCompat2.ColorUtils();
                    shaderColorUtils2.setLocalMatrix(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                    paint4.setShader(shaderColorUtils2);
                    paint4.setAlpha(Math.round(vFullPath.IsEnabledMessageCompanion * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(255);
                    paint4.setColor(VectorDrawableCompat.FlutterError(complexColorCompat2.IsEnabledMessage(), vFullPath.IsEnabledMessageCompanion));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(vFullPath.WakelockPlusApi * fMin * fColorUtils);
                canvas.drawPath(this.ICustomTabsCallbackDefault, paint4);
            }
        }

        private float ColorUtils(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fFlutterError = FlutterError(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            if (fMax > 0.0f) {
                return Math.abs(fFlutterError) / fMax;
            }
            return 0.0f;
        }

        public boolean IsEnabledMessage() {
            if (this.ColorUtilsCompanion == null) {
                this.ColorUtilsCompanion = Boolean.valueOf(this.Messages_gKt.ColorUtils());
            }
            return this.ColorUtilsCompanion.booleanValue();
        }

        public boolean IsEnabledMessage(int[] iArr) {
            return this.Messages_gKt.ColorUtils(iArr);
        }

        public void setRootAlpha(int i) {
            this.IsEnabledMessageCompanion = i;
        }

        public int getRootAlpha() {
            return this.IsEnabledMessageCompanion;
        }
    }

    static abstract class VObject {
        public boolean ColorUtils() {
            return false;
        }

        public boolean ColorUtils(int[] iArr) {
            return false;
        }

        private VObject() {
        }

        /* synthetic */ VObject(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    static class VGroup extends VObject {
        private float ArtificialStackFrames;
        int ColorUtils;
        final Matrix ColorUtilsCompanion;
        final Matrix FlutterError;
        float IsEnabledMessage;
        final ArrayList<VObject> IsEnabledMessageCompanion;
        private float Messages_gKt;
        private String ToggleMessage;
        private float ToggleMessageCompanion;
        private float WakelockPlusApi;
        private float WakelockPlusApiCodec;
        private float WakelockPlusApiCompanion;
        private int[] WakelockPlusApiCompanioncodec2;

        public VGroup(VGroup vGroup, ArrayMap<String, Object> arrayMap) {
            VPath vClipPath;
            super();
            this.FlutterError = new Matrix();
            this.IsEnabledMessageCompanion = new ArrayList<>();
            this.IsEnabledMessage = 0.0f;
            this.ToggleMessageCompanion = 0.0f;
            this.WakelockPlusApiCompanion = 0.0f;
            this.WakelockPlusApi = 1.0f;
            this.Messages_gKt = 1.0f;
            this.WakelockPlusApiCodec = 0.0f;
            this.ArtificialStackFrames = 0.0f;
            Matrix matrix = new Matrix();
            this.ColorUtilsCompanion = matrix;
            this.ToggleMessage = null;
            this.IsEnabledMessage = vGroup.IsEnabledMessage;
            this.ToggleMessageCompanion = vGroup.ToggleMessageCompanion;
            this.WakelockPlusApiCompanion = vGroup.WakelockPlusApiCompanion;
            this.WakelockPlusApi = vGroup.WakelockPlusApi;
            this.Messages_gKt = vGroup.Messages_gKt;
            this.WakelockPlusApiCodec = vGroup.WakelockPlusApiCodec;
            this.ArtificialStackFrames = vGroup.ArtificialStackFrames;
            this.WakelockPlusApiCompanioncodec2 = vGroup.WakelockPlusApiCompanioncodec2;
            String str = vGroup.ToggleMessage;
            this.ToggleMessage = str;
            this.ColorUtils = vGroup.ColorUtils;
            if (str != null) {
                arrayMap.put(str, this);
            }
            matrix.set(vGroup.ColorUtilsCompanion);
            ArrayList<VObject> arrayList = vGroup.IsEnabledMessageCompanion;
            for (int i = 0; i < arrayList.size(); i++) {
                VObject vObject = arrayList.get(i);
                if (vObject instanceof VGroup) {
                    this.IsEnabledMessageCompanion.add(new VGroup((VGroup) vObject, arrayMap));
                } else {
                    if (vObject instanceof VFullPath) {
                        vClipPath = new VFullPath((VFullPath) vObject);
                    } else if (vObject instanceof VClipPath) {
                        vClipPath = new VClipPath((VClipPath) vObject);
                    } else {
                        throw new IllegalStateException("Unknown object in the tree!");
                    }
                    this.IsEnabledMessageCompanion.add(vClipPath);
                    if (vClipPath.WakelockPlusApiCodec != null) {
                        arrayMap.put(vClipPath.WakelockPlusApiCodec, vClipPath);
                    }
                }
            }
        }

        public VGroup() {
            super();
            this.FlutterError = new Matrix();
            this.IsEnabledMessageCompanion = new ArrayList<>();
            this.IsEnabledMessage = 0.0f;
            this.ToggleMessageCompanion = 0.0f;
            this.WakelockPlusApiCompanion = 0.0f;
            this.WakelockPlusApi = 1.0f;
            this.Messages_gKt = 1.0f;
            this.WakelockPlusApiCodec = 0.0f;
            this.ArtificialStackFrames = 0.0f;
            this.ColorUtilsCompanion = new Matrix();
            this.ToggleMessage = null;
        }

        public void IsEnabledMessage(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayColorUtils = TypedArrayUtils.ColorUtils(resources, theme, attributeSet, AndroidResources.WakelockPlusApi);
            IsEnabledMessage(typedArrayColorUtils, xmlPullParser);
            typedArrayColorUtils.recycle();
        }

        private void IsEnabledMessage(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.WakelockPlusApiCompanioncodec2 = null;
            this.IsEnabledMessage = TypedArrayUtils.IsEnabledMessage(typedArray, xmlPullParser, "rotation", 5, this.IsEnabledMessage);
            this.ToggleMessageCompanion = typedArray.getFloat(1, this.ToggleMessageCompanion);
            this.WakelockPlusApiCompanion = typedArray.getFloat(2, this.WakelockPlusApiCompanion);
            this.WakelockPlusApi = TypedArrayUtils.IsEnabledMessage(typedArray, xmlPullParser, "scaleX", 3, this.WakelockPlusApi);
            this.Messages_gKt = TypedArrayUtils.IsEnabledMessage(typedArray, xmlPullParser, "scaleY", 4, this.Messages_gKt);
            this.WakelockPlusApiCodec = TypedArrayUtils.IsEnabledMessage(typedArray, xmlPullParser, "translateX", 6, this.WakelockPlusApiCodec);
            this.ArtificialStackFrames = TypedArrayUtils.IsEnabledMessage(typedArray, xmlPullParser, "translateY", 7, this.ArtificialStackFrames);
            String string = typedArray.getString(0);
            if (string != null) {
                this.ToggleMessage = string;
            }
            ColorUtilsCompanion();
        }

        private void ColorUtilsCompanion() {
            this.ColorUtilsCompanion.reset();
            this.ColorUtilsCompanion.postTranslate(-this.ToggleMessageCompanion, -this.WakelockPlusApiCompanion);
            this.ColorUtilsCompanion.postScale(this.WakelockPlusApi, this.Messages_gKt);
            this.ColorUtilsCompanion.postRotate(this.IsEnabledMessage, 0.0f, 0.0f);
            this.ColorUtilsCompanion.postTranslate(this.WakelockPlusApiCodec + this.ToggleMessageCompanion, this.ArtificialStackFrames + this.WakelockPlusApiCompanion);
        }

        public void setRotation(float f) {
            if (f != this.IsEnabledMessage) {
                this.IsEnabledMessage = f;
                ColorUtilsCompanion();
            }
        }

        public void setPivotX(float f) {
            if (f != this.ToggleMessageCompanion) {
                this.ToggleMessageCompanion = f;
                ColorUtilsCompanion();
            }
        }

        public void setPivotY(float f) {
            if (f != this.WakelockPlusApiCompanion) {
                this.WakelockPlusApiCompanion = f;
                ColorUtilsCompanion();
            }
        }

        public void setScaleX(float f) {
            if (f != this.WakelockPlusApi) {
                this.WakelockPlusApi = f;
                ColorUtilsCompanion();
            }
        }

        public void setScaleY(float f) {
            if (f != this.Messages_gKt) {
                this.Messages_gKt = f;
                ColorUtilsCompanion();
            }
        }

        public void setTranslateX(float f) {
            if (f != this.WakelockPlusApiCodec) {
                this.WakelockPlusApiCodec = f;
                ColorUtilsCompanion();
            }
        }

        public void setTranslateY(float f) {
            if (f != this.ArtificialStackFrames) {
                this.ArtificialStackFrames = f;
                ColorUtilsCompanion();
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.VObject
        public boolean ColorUtils() {
            for (int i = 0; i < this.IsEnabledMessageCompanion.size(); i++) {
                if (this.IsEnabledMessageCompanion.get(i).ColorUtils()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.VObject
        public boolean ColorUtils(int[] iArr) {
            boolean zColorUtils = false;
            for (int i = 0; i < this.IsEnabledMessageCompanion.size(); i++) {
                zColorUtils |= this.IsEnabledMessageCompanion.get(i).ColorUtils(iArr);
            }
            return zColorUtils;
        }

        public float getTranslateY() {
            return this.ArtificialStackFrames;
        }

        public float getTranslateX() {
            return this.WakelockPlusApiCodec;
        }

        public float getScaleY() {
            return this.Messages_gKt;
        }

        public float getScaleX() {
            return this.WakelockPlusApi;
        }

        public float getRotation() {
            return this.IsEnabledMessage;
        }

        public float getPivotY() {
            return this.WakelockPlusApiCompanion;
        }

        public float getPivotX() {
            return this.ToggleMessageCompanion;
        }

        public Matrix getLocalMatrix() {
            return this.ColorUtilsCompanion;
        }

        public String getGroupName() {
            return this.ToggleMessage;
        }
    }

    static abstract class VPath extends VObject {
        int ArtificialStackFrames;
        String WakelockPlusApiCodec;
        int WakelockPlusApiCompanionExternalSyntheticLambda0;
        protected PathParser.PathDataNode[] WakelockPlusApiCompanionExternalSyntheticLambda1;

        public boolean IsEnabledMessage() {
            return false;
        }

        public VPath() {
            super();
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
            this.ArtificialStackFrames = 0;
        }

        public VPath(VPath vPath) {
            super();
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
            this.ArtificialStackFrames = 0;
            this.WakelockPlusApiCodec = vPath.WakelockPlusApiCodec;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = vPath.WakelockPlusApiCompanionExternalSyntheticLambda0;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = PathParser.ColorUtils(vPath.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }

        public void FlutterError(Path path) {
            path.reset();
            PathParser.PathDataNode[] pathDataNodeArr = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (pathDataNodeArr != null) {
                PathParser.PathDataNode.ColorUtilsCompanion(pathDataNodeArr, path);
            }
        }

        public void setPathData(PathParser.PathDataNode[] pathDataNodeArr) {
            if (!PathParser.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1, pathDataNodeArr)) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = PathParser.ColorUtils(pathDataNodeArr);
            } else {
                PathParser.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1, pathDataNodeArr);
            }
        }

        public String getPathName() {
            return this.WakelockPlusApiCodec;
        }

        public PathParser.PathDataNode[] getPathData() {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }
    }

    static class VClipPath extends VPath {
        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.VPath
        public boolean IsEnabledMessage() {
            return true;
        }

        VClipPath() {
        }

        VClipPath(VClipPath vClipPath) {
            super(vClipPath);
        }

        public void IsEnabledMessageCompanion(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (TypedArrayUtils.ColorUtilsCompanion(xmlPullParser, "pathData")) {
                TypedArray typedArrayColorUtils = TypedArrayUtils.ColorUtils(resources, theme, attributeSet, AndroidResources.ToggleMessageCompanion);
                ColorUtilsCompanion(typedArrayColorUtils, xmlPullParser);
                typedArrayColorUtils.recycle();
            }
        }

        private void ColorUtilsCompanion(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.WakelockPlusApiCodec = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = PathParser.ColorUtilsCompanion(string2);
            }
            this.ArtificialStackFrames = TypedArrayUtils.ColorUtilsCompanion(typedArray, xmlPullParser, "fillType", 2, 0);
        }
    }

    static class VFullPath extends VPath {
        ComplexColorCompat ColorUtils;
        Paint.Cap ColorUtilsCompanion;
        float FlutterError;
        private int[] ICustomTabsCallback;
        ComplexColorCompat IsEnabledMessage;
        float IsEnabledMessageCompanion;
        Paint.Join Messages_gKt;
        float ToggleMessage;
        float ToggleMessageCompanion;
        float WakelockPlusApi;
        float WakelockPlusApiCompanion;
        float WakelockPlusApiCompanioncodec2;

        VFullPath() {
            this.WakelockPlusApi = 0.0f;
            this.IsEnabledMessageCompanion = 1.0f;
            this.FlutterError = 1.0f;
            this.WakelockPlusApiCompanioncodec2 = 0.0f;
            this.WakelockPlusApiCompanion = 1.0f;
            this.ToggleMessageCompanion = 0.0f;
            this.ColorUtilsCompanion = Paint.Cap.BUTT;
            this.Messages_gKt = Paint.Join.MITER;
            this.ToggleMessage = 4.0f;
        }

        VFullPath(VFullPath vFullPath) {
            super(vFullPath);
            this.WakelockPlusApi = 0.0f;
            this.IsEnabledMessageCompanion = 1.0f;
            this.FlutterError = 1.0f;
            this.WakelockPlusApiCompanioncodec2 = 0.0f;
            this.WakelockPlusApiCompanion = 1.0f;
            this.ToggleMessageCompanion = 0.0f;
            this.ColorUtilsCompanion = Paint.Cap.BUTT;
            this.Messages_gKt = Paint.Join.MITER;
            this.ToggleMessage = 4.0f;
            this.ICustomTabsCallback = vFullPath.ICustomTabsCallback;
            this.IsEnabledMessage = vFullPath.IsEnabledMessage;
            this.WakelockPlusApi = vFullPath.WakelockPlusApi;
            this.IsEnabledMessageCompanion = vFullPath.IsEnabledMessageCompanion;
            this.ColorUtils = vFullPath.ColorUtils;
            this.ArtificialStackFrames = vFullPath.ArtificialStackFrames;
            this.FlutterError = vFullPath.FlutterError;
            this.WakelockPlusApiCompanioncodec2 = vFullPath.WakelockPlusApiCompanioncodec2;
            this.WakelockPlusApiCompanion = vFullPath.WakelockPlusApiCompanion;
            this.ToggleMessageCompanion = vFullPath.ToggleMessageCompanion;
            this.ColorUtilsCompanion = vFullPath.ColorUtilsCompanion;
            this.Messages_gKt = vFullPath.Messages_gKt;
            this.ToggleMessage = vFullPath.ToggleMessage;
        }

        private Paint.Cap IsEnabledMessageCompanion(int i, Paint.Cap cap) {
            if (i == 0) {
                return Paint.Cap.BUTT;
            }
            if (i != 1) {
                return i != 2 ? cap : Paint.Cap.SQUARE;
            }
            return Paint.Cap.ROUND;
        }

        private Paint.Join FlutterError(int i, Paint.Join join) {
            if (i == 0) {
                return Paint.Join.MITER;
            }
            if (i != 1) {
                return i != 2 ? join : Paint.Join.BEVEL;
            }
            return Paint.Join.ROUND;
        }

        public void IsEnabledMessageCompanion(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayColorUtils = TypedArrayUtils.ColorUtils(resources, theme, attributeSet, AndroidResources.WakelockPlusApiCompanionExternalSyntheticLambda0);
            ColorUtilsCompanion(typedArrayColorUtils, xmlPullParser, theme);
            typedArrayColorUtils.recycle();
        }

        private void ColorUtilsCompanion(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.ICustomTabsCallback = null;
            if (TypedArrayUtils.ColorUtilsCompanion(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.WakelockPlusApiCodec = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1 = PathParser.ColorUtilsCompanion(string2);
                }
                this.ColorUtils = TypedArrayUtils.ColorUtilsCompanion(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.FlutterError = TypedArrayUtils.IsEnabledMessage(typedArray, xmlPullParser, "fillAlpha", 12, this.FlutterError);
                this.ColorUtilsCompanion = IsEnabledMessageCompanion(TypedArrayUtils.ColorUtilsCompanion(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.ColorUtilsCompanion);
                this.Messages_gKt = FlutterError(TypedArrayUtils.ColorUtilsCompanion(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.Messages_gKt);
                this.ToggleMessage = TypedArrayUtils.IsEnabledMessage(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.ToggleMessage);
                this.IsEnabledMessage = TypedArrayUtils.ColorUtilsCompanion(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.IsEnabledMessageCompanion = TypedArrayUtils.IsEnabledMessage(typedArray, xmlPullParser, "strokeAlpha", 11, this.IsEnabledMessageCompanion);
                this.WakelockPlusApi = TypedArrayUtils.IsEnabledMessage(typedArray, xmlPullParser, "strokeWidth", 4, this.WakelockPlusApi);
                this.WakelockPlusApiCompanion = TypedArrayUtils.IsEnabledMessage(typedArray, xmlPullParser, "trimPathEnd", 6, this.WakelockPlusApiCompanion);
                this.ToggleMessageCompanion = TypedArrayUtils.IsEnabledMessage(typedArray, xmlPullParser, "trimPathOffset", 7, this.ToggleMessageCompanion);
                this.WakelockPlusApiCompanioncodec2 = TypedArrayUtils.IsEnabledMessage(typedArray, xmlPullParser, "trimPathStart", 5, this.WakelockPlusApiCompanioncodec2);
                this.ArtificialStackFrames = TypedArrayUtils.ColorUtilsCompanion(typedArray, xmlPullParser, "fillType", 13, this.ArtificialStackFrames);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.VObject
        public boolean ColorUtils() {
            return this.ColorUtils.IsEnabledMessageCompanion() || this.IsEnabledMessage.IsEnabledMessageCompanion();
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.VObject
        public boolean ColorUtils(int[] iArr) {
            return this.IsEnabledMessage.ColorUtilsCompanion(iArr) | this.ColorUtils.ColorUtilsCompanion(iArr);
        }

        int getStrokeColor() {
            return this.IsEnabledMessage.IsEnabledMessage();
        }

        void setStrokeColor(int i) {
            this.IsEnabledMessage.IsEnabledMessage(i);
        }

        int getFillColor() {
            return this.ColorUtils.IsEnabledMessage();
        }

        void setFillColor(int i) {
            this.ColorUtils.IsEnabledMessage(i);
        }

        void setTrimPathStart(float f) {
            this.WakelockPlusApiCompanioncodec2 = f;
        }

        void setTrimPathOffset(float f) {
            this.ToggleMessageCompanion = f;
        }

        void setTrimPathEnd(float f) {
            this.WakelockPlusApiCompanion = f;
        }

        void setStrokeWidth(float f) {
            this.WakelockPlusApi = f;
        }

        void setStrokeAlpha(float f) {
            this.IsEnabledMessageCompanion = f;
        }

        void setFillAlpha(float f) {
            this.FlutterError = f;
        }

        float getTrimPathStart() {
            return this.WakelockPlusApiCompanioncodec2;
        }

        float getTrimPathOffset() {
            return this.ToggleMessageCompanion;
        }

        float getTrimPathEnd() {
            return this.WakelockPlusApiCompanion;
        }

        float getStrokeWidth() {
            return this.WakelockPlusApi;
        }

        float getStrokeAlpha() {
            return this.IsEnabledMessageCompanion;
        }

        float getFillAlpha() {
            return this.FlutterError;
        }
    }

    void ColorUtils(boolean z) {
        this.ColorUtils = z;
    }
}
