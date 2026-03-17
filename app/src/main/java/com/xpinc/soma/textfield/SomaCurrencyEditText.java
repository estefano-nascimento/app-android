package com.xpinc.soma.textfield;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatEditText;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.textfield.watcher.CurrencyWatcher;
import com.xpinc.soma.textfield.watcher.NumberFormatterWatcher;
import com.xpinc.soma.textfield.watcher.NumberWatcher;
import com.xpinc.soma.textfield.watcher.ResizableWatcher;
import com.xpinc.soma.textfield.watcher.WatcherHandler;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u008f\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0007*\u0001(\u0018\u0000 ^2\u00020\u0001:\u0001^B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ+\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u000f2\u001b\b\u0002\u0010-\u001a\u0015\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020+\u0018\u00010.¢\u0006\u0002\b/J\u000e\u00100\u001a\u00020+2\u0006\u0010,\u001a\u00020\u000fJ\u000e\u00101\u001a\u00020+2\u0006\u0010,\u001a\u00020\u000fJ\u001a\u00102\u001a\u00020+2\b\b\u0001\u00103\u001a\u00020\u00072\b\b\u0001\u00104\u001a\u00020\u0007J\u001a\u00105\u001a\u00020+2\b\b\u0001\u00103\u001a\u00020\u00072\b\b\u0001\u00104\u001a\u00020\u0007J\u0006\u00106\u001a\u00020+J\u0018\u00107\u001a\u00020+2\u0006\u00108\u001a\u00020\u00072\b\b\u0002\u00109\u001a\u00020\u0007J\u000e\u0010:\u001a\u00020+2\u0006\u0010\u001e\u001a\u00020\fJ\b\u0010;\u001a\u00020+H\u0002J\u001a\u0010<\u001a\u00020+2\u0006\u00108\u001a\u00020\u00072\b\b\u0002\u00109\u001a\u00020\u0007H\u0002J\b\u0010=\u001a\u00020+H\u0002J\b\u0010>\u001a\u00020+H\u0002J\b\u0010?\u001a\u00020+H\u0002J\u0006\u0010@\u001a\u00020+J(\u0010A\u001a\u00020+2\u0006\u0010B\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u00072\u0006\u0010D\u001a\u00020\u00072\u0006\u0010E\u001a\u00020\u0007H\u0014J\u0018\u0010F\u001a\u00020+2\u0006\u0010G\u001a\u00020\u00072\u0006\u0010H\u001a\u00020\u0007H\u0014J\u0018\u0010I\u001a\u00020+2\u0006\u0010J\u001a\u00020\u00072\u0006\u0010K\u001a\u00020\u0007H\u0014J\u0018\u0010L\u001a\u00020+2\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020NH\u0002J\b\u0010P\u001a\u00020+H\u0002J\u001a\u0010Q\u001a\u00020+*\u00020R2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020+0SH\u0002J\u0010\u0010T\u001a\u00020+2\u0006\u0010,\u001a\u00020\u000fH\u0002J\u001a\u0010U\u001a\u00020+2\u0006\u0010,\u001a\u00020\u000f2\b\b\u0002\u0010V\u001a\u00020\fH\u0002J\u0006\u0010W\u001a\u00020XJ\u000e\u0010Y\u001a\u00020+2\u0006\u0010#\u001a\u00020XJ\u0011\u0010Z\u001a\u00020+2\u0006\u0010#\u001a\u00020XH\u0086\u0002J\u0011\u0010[\u001a\u00020+2\u0006\u0010#\u001a\u00020XH\u0086\u0002J\u0011\u0010\\\u001a\u00020+2\u0006\u0010#\u001a\u00020XH\u0086\u0002J\u0011\u0010]\u001a\u00020+2\u0006\u0010#\u001a\u00020XH\u0086\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0011\u001a\u001a\u0012\u0004\u0012\u00020\u000f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R\u0010\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0004\n\u0002\u0010)¨\u0006_"}, d2 = {"Lcom/xpinc/soma/textfield/SomaCurrencyEditText;", "Landroidx/appcompat/widget/AppCompatEditText;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "autoResize", "", "watchHandlers", "", "Lcom/xpinc/soma/textfield/watcher/WatcherHandler;", "watchHandlersDebounce", "handlers", "", "Lkotlin/Pair;", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "numberFormatter", "Lcom/xpinc/soma/textfield/watcher/NumberFormatterWatcher;", "resizableWatcher", "Lcom/xpinc/soma/textfield/watcher/ResizableWatcher;", "backgroundError", "normalBackground", "Landroid/graphics/drawable/Drawable;", "preventSelectionChange", "disabled", "isDisabled", "()Z", "setDisabled", "(Z)V", "value", "hasError", "getHasError", "setHasError", "generalWatcher", "com/xpinc/soma/textfield/SomaCurrencyEditText$generalWatcher$1", "Lcom/xpinc/soma/textfield/SomaCurrencyEditText$generalWatcher$1;", "addFormatWatcher", "", "watcher", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "replaceWatcher", "removeWatcher", "setTexSize", "min", "max", "enableAutoSize", "disableAutoSize", "settFormat", "format", "decimals", "setDisabledValue", "changeBackground", "setupFormat", "addHandlerWatch", "triggerFormatter", "triggerDebouncedWatchers", "triggerAllWatchers", "onSizeChanged", "width", "height", "oldwidth", "oldheight", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onSelectionChanged", "selStart", "selEnd", "setupAutoResize", "minTextSize", "", "maxTextSize", "hideKeyboard", "runSafely", "Landroid/text/TextWatcher;", "Lkotlin/Function0;", "addHandler", "cancelHandler", "reScheduled", "getValue", "", "replace", "plus", "minus", TtmlNode.TAG_DIV, "times", "Companion", "textfield_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCurrencyEditText extends AppCompatEditText {
    public static final Companion ColorUtils = new Companion(null);
    public NumberFormatterWatcher ColorUtilsCompanion;
    public boolean FlutterError;
    public final SomaCurrencyEditText$generalWatcher$1 IsEnabledMessage;
    public final Set<WatcherHandler> IsEnabledMessageCompanion;
    private Drawable Messages_gKt;
    private boolean ToggleMessage;
    private boolean ToggleMessageCompanion;
    private int WakelockPlusApi;
    private final Map<WatcherHandler, Pair<Handler, Runnable>> WakelockPlusApiCompanion;
    private final Set<WatcherHandler> WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final ResizableWatcher WakelockPlusApiCompanionExternalSyntheticLambda1;
    private boolean hasError;

    public /* synthetic */ SomaCurrencyEditText(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? android.R.attr.editTextStyle : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCurrencyEditText(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = linkedHashSet;
        this.IsEnabledMessageCompanion = new LinkedHashSet();
        this.WakelockPlusApiCompanion = new LinkedHashMap();
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "");
        ResizableWatcher resizableWatcher = new ResizableWatcher(resources);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = resizableWatcher;
        SomaCurrencyEditText$generalWatcher$1 somaCurrencyEditText$generalWatcher$1 = new SomaCurrencyEditText$generalWatcher$1(this);
        this.IsEnabledMessage = somaCurrencyEditText$generalWatcher$1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.IMediaControllerCallbackStub, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaSession, getResources().getDimension(R.dimen.ColorUtils));
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaSessionStubProxy, getTextSize());
        int i3 = typedArrayObtainStyledAttributes.getInt(R.styleable.RatingCompatStyle, -1);
        int i4 = typedArrayObtainStyledAttributes.getInt(R.styleable.IMediaControllerCallbackDefault, 2);
        this.WakelockPlusApi = typedArrayObtainStyledAttributes.getResourceId(R.styleable.IMediaControllerCallbackStubProxy, 0);
        this.ToggleMessage = typedArrayObtainStyledAttributes.getBoolean(R.styleable.IMediaControllerCallback, false);
        this.ToggleMessageCompanion = typedArrayObtainStyledAttributes.getBoolean(R.styleable.IMediaControllerCallback_Parcel, false);
        typedArrayObtainStyledAttributes.recycle();
        boolean z = this.ToggleMessage;
        if (z && z) {
            resizableWatcher.FlutterError = dimension;
            resizableWatcher.IsEnabledMessageCompanion = dimension2;
            linkedHashSet.add(resizableWatcher);
        }
        ColorUtilsCompanion(i3, i4);
        if (linkedHashSet.size() > 0) {
            addTextChangedListener(somaCurrencyEditText$generalWatcher$1);
        }
        this.Messages_gKt = getBackground();
    }

    public final void setHasError(boolean z) {
        this.hasError = z;
        if (!z) {
            this.Messages_gKt = getBackground();
        }
        if (this.hasError) {
            setBackgroundResource(this.WakelockPlusApi);
        }
    }

    public static /* synthetic */ void FlutterError(SomaCurrencyEditText somaCurrencyEditText, WatcherHandler watcherHandler) {
        Intrinsics.checkNotNullParameter(watcherHandler, "");
        boolean z = somaCurrencyEditText.WakelockPlusApiCompanionExternalSyntheticLambda0.size() == 0 && somaCurrencyEditText.IsEnabledMessageCompanion.size() == 0;
        boolean z2 = watcherHandler instanceof NumberFormatterWatcher;
        if (z2) {
            CollectionsKt.removeAll(somaCurrencyEditText.WakelockPlusApiCompanionExternalSyntheticLambda0, new Function1() { // from class: com.xpinc.soma.textfield.SomaCurrencyEditText$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SomaCurrencyEditText.ColorUtils((WatcherHandler) obj));
                }
            });
            somaCurrencyEditText.ColorUtilsCompanion = (NumberFormatterWatcher) watcherHandler;
        }
        if (!z2 && watcherHandler.getWakelockPlusApiCodec() != -1) {
            somaCurrencyEditText.IsEnabledMessageCompanion.add(watcherHandler);
        } else {
            somaCurrencyEditText.WakelockPlusApiCompanionExternalSyntheticLambda0.add(watcherHandler);
        }
        somaCurrencyEditText.ColorUtilsCompanion();
        if (z) {
            somaCurrencyEditText.addTextChangedListener(somaCurrencyEditText.IsEnabledMessage);
        }
    }

    public final void IsEnabledMessageCompanion(WatcherHandler watcherHandler) {
        Intrinsics.checkNotNullParameter(watcherHandler, "");
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.remove(watcherHandler);
        this.IsEnabledMessageCompanion.remove(watcherHandler);
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.size() == 0 && this.IsEnabledMessageCompanion.size() == 0) {
            removeTextChangedListener(this.IsEnabledMessage);
        }
    }

    public final void setTexSize(int min, int max) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError = getResources().getDimension(min);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion = getResources().getDimension(min);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion.clear();
        ColorUtilsCompanion();
    }

    public static /* synthetic */ void settFormat$default(SomaCurrencyEditText somaCurrencyEditText, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 2;
        }
        somaCurrencyEditText.settFormat(i, i2);
    }

    public final void settFormat(int format, int decimals) {
        boolean z = this.WakelockPlusApiCompanionExternalSyntheticLambda0.size() == 0 && this.IsEnabledMessageCompanion.size() == 0;
        ColorUtilsCompanion(format, decimals);
        if (z) {
            addTextChangedListener(this.IsEnabledMessage);
        }
    }

    private final void ColorUtilsCompanion(int i, int i2) {
        NumberWatcher numberWatcher;
        if (i == 0) {
            setInputType(2);
            numberWatcher = new NumberWatcher(this, i2);
        } else if (i == 1) {
            setInputType(2);
            numberWatcher = new CurrencyWatcher(this, i2, false, 4, null);
        } else if (i != 2) {
            if (i == 3) {
                setInputType(1);
            }
            numberWatcher = null;
        } else {
            setInputType(2);
            numberWatcher = new CurrencyWatcher(this, i2, false);
        }
        this.ColorUtilsCompanion = numberWatcher;
        if (numberWatcher != null) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.add(numberWatcher);
        }
    }

    public final void ColorUtilsCompanion() {
        for (final WatcherHandler watcherHandler : CollectionsKt.sortedWith(this.WakelockPlusApiCompanionExternalSyntheticLambda0, new Comparator() { // from class: com.xpinc.soma.textfield.SomaCurrencyEditText$triggerFormatter$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((WatcherHandler) t).IsEnabledMessage().IsEnabledMessage), Integer.valueOf(((WatcherHandler) t2).IsEnabledMessage().IsEnabledMessage));
            }
        })) {
            SomaCurrencyEditText$generalWatcher$1 somaCurrencyEditText$generalWatcher$1 = this.IsEnabledMessage;
            Function0 function0 = new Function0() { // from class: com.xpinc.soma.textfield.SomaCurrencyEditText$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SomaCurrencyEditText.ColorUtilsCompanion(watcherHandler, this);
                }
            };
            removeTextChangedListener(somaCurrencyEditText$generalWatcher$1);
            function0.invoke();
            addTextChangedListener(somaCurrencyEditText$generalWatcher$1);
        }
    }

    @Override // android.view.View
    protected final void onSizeChanged(int width, int height, int oldwidth, int oldheight) {
        super.onSizeChanged(width, height, oldwidth, oldheight);
        if (this.ToggleMessage) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion.clear();
            ResizableWatcher resizableWatcher = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNullParameter(this, "");
            resizableWatcher.IsEnabledMessage(String.valueOf(getText()), this);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected final void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (this.ToggleMessage) {
            ResizableWatcher resizableWatcher = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int measuredWidth = getMeasuredWidth();
            int paddingStart = getPaddingStart();
            int paddingEnd = getPaddingEnd();
            TextPaint paint = getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "");
            Intrinsics.checkNotNullParameter(paint, "");
            resizableWatcher.ColorUtils.set(paint);
            resizableWatcher.IsEnabledMessage = (measuredWidth - paddingStart) - paddingEnd;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion.clear();
        }
    }

    @Override // android.widget.TextView
    protected final void onSelectionChanged(int selStart, int selEnd) {
        if (this.ToggleMessageCompanion) {
            setSelection(String.valueOf(getText()).length());
        } else {
            super.onSelectionChanged(selStart, selEnd);
        }
    }

    public final void IsEnabledMessageCompanion(WatcherHandler watcherHandler, boolean z) {
        Pair<Handler, Runnable> pair = this.WakelockPlusApiCompanion.get(watcherHandler);
        if (pair != null) {
            pair.getFirst().removeCallbacks(pair.getSecond());
        }
        this.WakelockPlusApiCompanion.remove(watcherHandler);
        if (z) {
            return;
        }
        watcherHandler.ColorUtilsCompanion();
    }

    public final double IsEnabledMessageCompanion() {
        NumberFormatterWatcher numberFormatterWatcher = this.ColorUtilsCompanion;
        return numberFormatterWatcher != null ? numberFormatterWatcher.ColorUtils(String.valueOf(numberFormatterWatcher.ColorUtilsCompanion.getText())) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/xpinc/soma/textfield/SomaCurrencyEditText$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(WatcherHandler watcherHandler, SomaCurrencyEditText somaCurrencyEditText) {
        Intrinsics.checkNotNullParameter(watcherHandler, "");
        Intrinsics.checkNotNullParameter(somaCurrencyEditText, "");
        watcherHandler.IsEnabledMessageCompanion(somaCurrencyEditText);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void ColorUtilsCompanion(final SomaCurrencyEditText somaCurrencyEditText, final WatcherHandler watcherHandler) {
        Intrinsics.checkNotNullParameter(somaCurrencyEditText, "");
        Intrinsics.checkNotNullParameter(watcherHandler, "");
        SomaCurrencyEditText$generalWatcher$1 somaCurrencyEditText$generalWatcher$1 = somaCurrencyEditText.IsEnabledMessage;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.textfield.SomaCurrencyEditText$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCurrencyEditText.FlutterError(watcherHandler, somaCurrencyEditText);
            }
        };
        somaCurrencyEditText.removeTextChangedListener(somaCurrencyEditText$generalWatcher$1);
        function0.invoke();
        somaCurrencyEditText.addTextChangedListener(somaCurrencyEditText$generalWatcher$1);
        somaCurrencyEditText.IsEnabledMessageCompanion(watcherHandler, false);
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(WatcherHandler watcherHandler) {
        Intrinsics.checkNotNullParameter(watcherHandler, "");
        return watcherHandler instanceof ResizableWatcher;
    }

    public static /* synthetic */ boolean ColorUtils(WatcherHandler watcherHandler) {
        Intrinsics.checkNotNullParameter(watcherHandler, "");
        return watcherHandler instanceof NumberFormatterWatcher;
    }

    public static /* synthetic */ Unit ColorUtils(WatcherHandler watcherHandler, SomaCurrencyEditText somaCurrencyEditText) {
        Intrinsics.checkNotNullParameter(watcherHandler, "");
        Intrinsics.checkNotNullParameter(somaCurrencyEditText, "");
        watcherHandler.IsEnabledMessageCompanion(somaCurrencyEditText);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit FlutterError(WatcherHandler watcherHandler, SomaCurrencyEditText somaCurrencyEditText) {
        Intrinsics.checkNotNullParameter(watcherHandler, "");
        Intrinsics.checkNotNullParameter(somaCurrencyEditText, "");
        watcherHandler.IsEnabledMessageCompanion(somaCurrencyEditText);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void ColorUtils(final SomaCurrencyEditText somaCurrencyEditText, final WatcherHandler watcherHandler) {
        somaCurrencyEditText.IsEnabledMessageCompanion(watcherHandler, true);
        Runnable runnable = new Runnable() { // from class: com.xpinc.soma.textfield.SomaCurrencyEditText$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                SomaCurrencyEditText.ColorUtilsCompanion(this.IsEnabledMessage, watcherHandler);
            }
        };
        Handler handler = new Handler();
        handler.postDelayed(runnable, watcherHandler.getWakelockPlusApiCodec());
        somaCurrencyEditText.WakelockPlusApiCompanion.put(watcherHandler, new Pair<>(handler, runnable));
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(SomaCurrencyEditText somaCurrencyEditText, TextWatcher textWatcher, Function0 function0) {
        somaCurrencyEditText.removeTextChangedListener(textWatcher);
        function0.invoke();
        somaCurrencyEditText.addTextChangedListener(textWatcher);
    }

    public final void setDisabledValue(boolean disabled) {
        boolean z = !disabled;
        setFocusable(z);
        setEnabled(z);
        setCursorVisible(z);
        if (disabled) {
            setKeyListener(null);
            setBackgroundColor(0);
        }
        this.FlutterError = disabled;
    }

    public final boolean getHasError() {
        return this.hasError;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCurrencyEditText(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCurrencyEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCurrencyEditText(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
