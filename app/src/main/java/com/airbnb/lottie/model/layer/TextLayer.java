package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.FontAssetDelegate;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.TextDelegate;
import com.airbnb.lottie.animation.content.ContentGroup;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TextKeyframeAnimation;
import com.airbnb.lottie.manager.FontAssetManager;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import com.dynatrace.android.agent.Global;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TextLayer extends BaseLayer {
    private final LongSparseArray<String> codePointCache;
    private BaseKeyframeAnimation<Integer, Integer> colorAnimation;
    private final LottieComposition composition;
    private final Map<FontCharacter, List<ContentGroup>> contentsForCharacter;
    private final Paint fillPaint;
    private final LottieDrawable lottieDrawable;
    private final Matrix matrix;
    private final RectF rectF;
    private final StringBuilder stringBuilder;
    private BaseKeyframeAnimation<Integer, Integer> strokeColorAnimation;
    private final Paint strokePaint;
    private BaseKeyframeAnimation<Float, Float> strokeWidthAnimation;
    private final TextKeyframeAnimation textAnimation;
    private BaseKeyframeAnimation<Float, Float> trackingAnimation;

    TextLayer(LottieDrawable lottieDrawable, Layer layer) {
        super(lottieDrawable, layer);
        this.stringBuilder = new StringBuilder(2);
        this.rectF = new RectF();
        this.matrix = new Matrix();
        int i = 1;
        this.fillPaint = new Paint(i) { // from class: com.airbnb.lottie.model.layer.TextLayer.1
            {
                setStyle(Paint.Style.FILL);
            }
        };
        this.strokePaint = new Paint(i) { // from class: com.airbnb.lottie.model.layer.TextLayer.2
            {
                setStyle(Paint.Style.STROKE);
            }
        };
        this.contentsForCharacter = new HashMap();
        this.codePointCache = new LongSparseArray<>();
        this.lottieDrawable = lottieDrawable;
        this.composition = layer.getComposition();
        TextKeyframeAnimation textKeyframeAnimation = new TextKeyframeAnimation(layer.getText().keyframes);
        this.textAnimation = textKeyframeAnimation;
        textKeyframeAnimation.IsEnabledMessageCompanion.add(this);
        addAnimation(textKeyframeAnimation);
        AnimatableTextProperties textProperties = layer.getTextProperties();
        if (textProperties != null && textProperties.color != null) {
            BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimationCreateAnimation = textProperties.color.createAnimation();
            this.colorAnimation = baseKeyframeAnimationCreateAnimation;
            baseKeyframeAnimationCreateAnimation.IsEnabledMessageCompanion.add(this);
            addAnimation(this.colorAnimation);
        }
        if (textProperties != null && textProperties.stroke != null) {
            BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimationCreateAnimation2 = textProperties.stroke.createAnimation();
            this.strokeColorAnimation = baseKeyframeAnimationCreateAnimation2;
            baseKeyframeAnimationCreateAnimation2.IsEnabledMessageCompanion.add(this);
            addAnimation(this.strokeColorAnimation);
        }
        if (textProperties != null && textProperties.strokeWidth != null) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationCreateAnimation3 = textProperties.strokeWidth.createAnimation();
            this.strokeWidthAnimation = baseKeyframeAnimationCreateAnimation3;
            baseKeyframeAnimationCreateAnimation3.IsEnabledMessageCompanion.add(this);
            addAnimation(this.strokeWidthAnimation);
        }
        if (textProperties == null || textProperties.tracking == null) {
            return;
        }
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationCreateAnimation4 = textProperties.tracking.createAnimation();
        this.trackingAnimation = baseKeyframeAnimationCreateAnimation4;
        baseKeyframeAnimationCreateAnimation4.IsEnabledMessageCompanion.add(this);
        addAnimation(this.trackingAnimation);
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.animation.content.DrawingContent
    public void getBounds(RectF rectF, Matrix matrix, boolean z) {
        super.getBounds(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, this.composition.FlutterError.width(), this.composition.FlutterError.height());
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    void drawLayer(Canvas canvas, Matrix matrix, int i) {
        canvas.save();
        LottieDrawable lottieDrawable = this.lottieDrawable;
        if (lottieDrawable.WakelockPlusApiCompanionExternalSyntheticLambda0 != null || lottieDrawable.ColorUtils.ColorUtils.IsEnabledMessage() <= 0) {
            canvas.setMatrix(matrix);
        }
        DocumentData documentDataIsEnabledMessage = this.textAnimation.IsEnabledMessage();
        Font font = this.composition.IsEnabledMessage.get(documentDataIsEnabledMessage.fontName);
        if (font == null) {
            canvas.restore();
            return;
        }
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation = this.colorAnimation;
        if (baseKeyframeAnimation != null) {
            this.fillPaint.setColor(baseKeyframeAnimation.IsEnabledMessage().intValue());
        } else {
            this.fillPaint.setColor(documentDataIsEnabledMessage.color);
        }
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation2 = this.strokeColorAnimation;
        if (baseKeyframeAnimation2 != null) {
            this.strokePaint.setColor(baseKeyframeAnimation2.IsEnabledMessage().intValue());
        } else {
            this.strokePaint.setColor(documentDataIsEnabledMessage.strokeColor);
        }
        int iIntValue = ((this.transform.ColorUtilsCompanion == null ? 100 : this.transform.ColorUtilsCompanion.IsEnabledMessage().intValue()) * 255) / 100;
        this.fillPaint.setAlpha(iIntValue);
        this.strokePaint.setAlpha(iIntValue);
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation3 = this.strokeWidthAnimation;
        if (baseKeyframeAnimation3 != null) {
            this.strokePaint.setStrokeWidth(baseKeyframeAnimation3.IsEnabledMessage().floatValue());
        } else {
            this.strokePaint.setStrokeWidth((float) (documentDataIsEnabledMessage.strokeWidth * ((double) Utils.IsEnabledMessageCompanion()) * ((double) Utils.ColorUtilsCompanion(matrix))));
        }
        LottieDrawable lottieDrawable2 = this.lottieDrawable;
        if (lottieDrawable2.WakelockPlusApiCompanionExternalSyntheticLambda0 == null && lottieDrawable2.ColorUtils.ColorUtils.IsEnabledMessage() > 0) {
            drawTextGlyphs(documentDataIsEnabledMessage, matrix, font, canvas);
        } else {
            drawTextWithFont(documentDataIsEnabledMessage, font, matrix, canvas);
        }
        canvas.restore();
    }

    private void drawTextGlyphs(DocumentData documentData, Matrix matrix, Font font, Canvas canvas) {
        float f = ((float) documentData.size) / 100.0f;
        float fColorUtilsCompanion = Utils.ColorUtilsCompanion(matrix);
        String str = documentData.text;
        float fIsEnabledMessageCompanion = ((float) documentData.lineHeight) * Utils.IsEnabledMessageCompanion();
        List<String> textLines = getTextLines(str);
        int size = textLines.size();
        for (int i = 0; i < size; i++) {
            String str2 = textLines.get(i);
            float textLineWidthForGlyphs = getTextLineWidthForGlyphs(str2, font, f, fColorUtilsCompanion);
            canvas.save();
            applyJustification(documentData.justification, canvas, textLineWidthForGlyphs);
            canvas.translate(0.0f, (i * fIsEnabledMessageCompanion) - (((size - 1) * fIsEnabledMessageCompanion) / 2.0f));
            drawGlyphTextLine(str2, documentData, matrix, font, canvas, fColorUtilsCompanion, f);
            canvas.restore();
        }
    }

    private void drawGlyphTextLine(String str, DocumentData documentData, Matrix matrix, Font font, Canvas canvas, float f, float f2) {
        for (int i = 0; i < str.length(); i++) {
            FontCharacter fontCharacterIsEnabledMessageCompanion = this.composition.ColorUtils.IsEnabledMessageCompanion(FontCharacter.hashFor(str.charAt(i), font.getFamily(), font.getStyle()));
            if (fontCharacterIsEnabledMessageCompanion != null) {
                drawCharacterAsGlyph(fontCharacterIsEnabledMessageCompanion, matrix, f2, documentData, canvas);
                float width = (float) fontCharacterIsEnabledMessageCompanion.getWidth();
                float fIsEnabledMessageCompanion = Utils.IsEnabledMessageCompanion();
                float fFloatValue = documentData.tracking / 10.0f;
                BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation = this.trackingAnimation;
                if (baseKeyframeAnimation != null) {
                    fFloatValue += baseKeyframeAnimation.IsEnabledMessage().floatValue();
                }
                canvas.translate((width * f2 * fIsEnabledMessageCompanion * f) + (fFloatValue * f), 0.0f);
            }
        }
    }

    private void drawTextWithFont(DocumentData documentData, Font font, Matrix matrix, Canvas canvas) {
        FontAssetManager fontAssetManager;
        float fColorUtilsCompanion = Utils.ColorUtilsCompanion(matrix);
        LottieDrawable lottieDrawable = this.lottieDrawable;
        String family = font.getFamily();
        String style = font.getStyle();
        Typeface typefaceFlutterError = null;
        if (lottieDrawable.getCallback() == null) {
            fontAssetManager = null;
        } else {
            if (lottieDrawable.ToggleMessageCompanion == null) {
                lottieDrawable.ToggleMessageCompanion = new FontAssetManager(lottieDrawable.getCallback(), lottieDrawable.IsEnabledMessage);
            }
            fontAssetManager = lottieDrawable.ToggleMessageCompanion;
        }
        if (fontAssetManager != null) {
            fontAssetManager.ToggleMessageCompanion.set(family, style);
            typefaceFlutterError = fontAssetManager.ColorUtilsCompanion.get(fontAssetManager.ToggleMessageCompanion);
            if (typefaceFlutterError == null) {
                Typeface typefaceCreateFromAsset = fontAssetManager.IsEnabledMessage.get(family);
                if (typefaceCreateFromAsset == null) {
                    FontAssetDelegate fontAssetDelegate = fontAssetManager.ColorUtils;
                    FontAssetDelegate fontAssetDelegate2 = fontAssetManager.ColorUtils;
                    StringBuilder sb = new StringBuilder("fonts/");
                    sb.append(family);
                    sb.append(fontAssetManager.IsEnabledMessageCompanion);
                    typefaceCreateFromAsset = Typeface.createFromAsset(fontAssetManager.FlutterError, sb.toString());
                    fontAssetManager.IsEnabledMessage.put(family, typefaceCreateFromAsset);
                }
                typefaceFlutterError = FontAssetManager.FlutterError(typefaceCreateFromAsset, style);
                fontAssetManager.ColorUtilsCompanion.put(fontAssetManager.ToggleMessageCompanion, typefaceFlutterError);
            }
        }
        if (typefaceFlutterError == null) {
            return;
        }
        String str = documentData.text;
        TextDelegate textDelegate = this.lottieDrawable.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (textDelegate != null) {
            if (textDelegate.ColorUtils && textDelegate.FlutterError.containsKey(str)) {
                str = textDelegate.FlutterError.get(str);
            } else if (textDelegate.ColorUtils) {
                textDelegate.FlutterError.put(str, str);
            }
        }
        this.fillPaint.setTypeface(typefaceFlutterError);
        this.fillPaint.setTextSize((float) (documentData.size * ((double) Utils.IsEnabledMessageCompanion())));
        this.strokePaint.setTypeface(this.fillPaint.getTypeface());
        this.strokePaint.setTextSize(this.fillPaint.getTextSize());
        float fIsEnabledMessageCompanion = ((float) documentData.lineHeight) * Utils.IsEnabledMessageCompanion();
        List<String> textLines = getTextLines(str);
        int size = textLines.size();
        for (int i = 0; i < size; i++) {
            String str2 = textLines.get(i);
            applyJustification(documentData.justification, canvas, this.strokePaint.measureText(str2));
            canvas.translate(0.0f, (i * fIsEnabledMessageCompanion) - (((size - 1) * fIsEnabledMessageCompanion) / 2.0f));
            drawFontTextLine(str2, documentData, canvas, fColorUtilsCompanion);
            canvas.setMatrix(matrix);
        }
    }

    private List<String> getTextLines(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll(Global.NEWLINE, "\r").split("\r"));
    }

    private void drawFontTextLine(String str, DocumentData documentData, Canvas canvas, float f) {
        int length = 0;
        while (length < str.length()) {
            String strCodePointToString = codePointToString(str, length);
            length += strCodePointToString.length();
            drawCharacterFromFont(strCodePointToString, documentData, canvas);
            float fMeasureText = this.fillPaint.measureText(strCodePointToString, 0, 1);
            float fFloatValue = documentData.tracking / 10.0f;
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation = this.trackingAnimation;
            if (baseKeyframeAnimation != null) {
                fFloatValue += baseKeyframeAnimation.IsEnabledMessage().floatValue();
            }
            canvas.translate(fMeasureText + (fFloatValue * f), 0.0f);
        }
    }

    private float getTextLineWidthForGlyphs(String str, Font font, float f, float f2) {
        float width = 0.0f;
        for (int i = 0; i < str.length(); i++) {
            FontCharacter fontCharacterIsEnabledMessageCompanion = this.composition.ColorUtils.IsEnabledMessageCompanion(FontCharacter.hashFor(str.charAt(i), font.getFamily(), font.getStyle()));
            if (fontCharacterIsEnabledMessageCompanion != null) {
                width = (float) (((double) width) + (fontCharacterIsEnabledMessageCompanion.getWidth() * ((double) f) * ((double) Utils.IsEnabledMessageCompanion()) * ((double) f2)));
            }
        }
        return width;
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.model.layer.TextLayer$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$airbnb$lottie$model$DocumentData$Justification;

        static {
            int[] iArr = new int[DocumentData.Justification.values().length];
            $SwitchMap$com$airbnb$lottie$model$DocumentData$Justification = iArr;
            try {
                iArr[DocumentData.Justification.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$DocumentData$Justification[DocumentData.Justification.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$DocumentData$Justification[DocumentData.Justification.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void applyJustification(DocumentData.Justification justification, Canvas canvas, float f) {
        int i = AnonymousClass3.$SwitchMap$com$airbnb$lottie$model$DocumentData$Justification[justification.ordinal()];
        if (i == 2) {
            canvas.translate(-f, 0.0f);
        } else if (i == 3) {
            canvas.translate((-f) / 2.0f, 0.0f);
        }
    }

    private void drawCharacterAsGlyph(FontCharacter fontCharacter, Matrix matrix, float f, DocumentData documentData, Canvas canvas) {
        List<ContentGroup> contentsForCharacter = getContentsForCharacter(fontCharacter);
        for (int i = 0; i < contentsForCharacter.size(); i++) {
            Path pathColorUtils = contentsForCharacter.get(i).ColorUtils();
            pathColorUtils.computeBounds(this.rectF, false);
            this.matrix.set(matrix);
            this.matrix.preTranslate(0.0f, ((float) (-documentData.baselineShift)) * Utils.IsEnabledMessageCompanion());
            this.matrix.preScale(f, f);
            pathColorUtils.transform(this.matrix);
            if (documentData.strokeOverFill) {
                drawGlyph(pathColorUtils, this.fillPaint, canvas);
                drawGlyph(pathColorUtils, this.strokePaint, canvas);
            } else {
                drawGlyph(pathColorUtils, this.strokePaint, canvas);
                drawGlyph(pathColorUtils, this.fillPaint, canvas);
            }
        }
    }

    private void drawGlyph(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    private void drawCharacterFromFont(String str, DocumentData documentData, Canvas canvas) {
        if (documentData.strokeOverFill) {
            drawCharacter(str, this.fillPaint, canvas);
            drawCharacter(str, this.strokePaint, canvas);
        } else {
            drawCharacter(str, this.strokePaint, canvas);
            drawCharacter(str, this.fillPaint, canvas);
        }
    }

    private void drawCharacter(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    private List<ContentGroup> getContentsForCharacter(FontCharacter fontCharacter) {
        if (this.contentsForCharacter.containsKey(fontCharacter)) {
            return this.contentsForCharacter.get(fontCharacter);
        }
        List<ShapeGroup> shapes = fontCharacter.getShapes();
        int size = shapes.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new ContentGroup(this.lottieDrawable, this, shapes.get(i)));
        }
        this.contentsForCharacter.put(fontCharacter, arrayList);
        return arrayList;
    }

    private String codePointToString(String str, int i) {
        int iCodePointAt = str.codePointAt(i);
        int iCharCount = Character.charCount(iCodePointAt) + i;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!isModifier(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j = iCodePointAt;
        if (this.codePointCache.IsEnabledMessageCompanion(j) >= 0) {
            return this.codePointCache.FlutterError(j);
        }
        this.stringBuilder.setLength(0);
        while (i < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i);
            this.stringBuilder.appendCodePoint(iCodePointAt3);
            i += Character.charCount(iCodePointAt3);
        }
        String string = this.stringBuilder.toString();
        this.codePointCache.FlutterError(j, string);
        return string;
    }

    private boolean isModifier(int i) {
        return Character.getType(i) == 16 || Character.getType(i) == 27 || Character.getType(i) == 6 || Character.getType(i) == 28 || Character.getType(i) == 19;
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.model.KeyPathElement
    public <T> void addValueCallback(T t, LottieValueCallback<T> lottieValueCallback) {
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation;
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation2;
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation3;
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation4;
        super.addValueCallback(t, lottieValueCallback);
        if (t == LottieProperty.ColorUtils && (baseKeyframeAnimation4 = this.colorAnimation) != null) {
            baseKeyframeAnimation4.IsEnabledMessageCompanion(lottieValueCallback);
            return;
        }
        if (t == LottieProperty._BOUNDARY && (baseKeyframeAnimation3 = this.strokeColorAnimation) != null) {
            baseKeyframeAnimation3.IsEnabledMessageCompanion(lottieValueCallback);
            return;
        }
        if (t == LottieProperty.ICustomTabsCallbackDefault && (baseKeyframeAnimation2 = this.strokeWidthAnimation) != null) {
            baseKeyframeAnimation2.IsEnabledMessageCompanion(lottieValueCallback);
        } else {
            if (t != LottieProperty.ICustomTabsCallback || (baseKeyframeAnimation = this.trackingAnimation) == null) {
                return;
            }
            baseKeyframeAnimation.IsEnabledMessageCompanion(lottieValueCallback);
        }
    }
}
