package androidx.compose.ui.text.input;

import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.input.pointer.PositionCalculator;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeOptions;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001HB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0006\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJM\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00182\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0012\u0004\u0012\u00020\r0\u00192\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\r0\u0019H\u0016¢\u0006\u0004\b\u0016\u0010\u001dJ\u000f\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u000fJ!\u0010\u001e\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0005\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJK\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020 2\u0006\u0010\t\u001a\u00020!2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\r0\u00192\u0006\u0010#\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010%R\u001b\u0010\u0016\u001a\u00020&8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010\u0011\u001a\u00020*8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010\u000e\u001a\u00020-8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010.R\u0018\u0010\u0014\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u0010\u001e\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b(\u00103R\"\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020605048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0011\u00107R\u0016\u00109\u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u00108R\u0014\u0010+\u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010:\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b9\u0010<R(\u00100\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0012\u0004\u0012\u00020\r0\u00198\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\"\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\r0\u00198\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b?\u0010>R\u001e\u0010A\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00178\u0000@BX\u0081\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010@R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00130B8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u001a\u0010C\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\b\u001e\u0010G"}, d2 = {"Landroidx/compose/ui/text/input/TextInputServiceAndroid;", "Landroidx/compose/ui/text/input/PlatformTextInputService;", "Landroid/view/View;", "p0", "Landroidx/compose/ui/input/pointer/PositionCalculator;", "p1", "<init>", "(Landroid/view/View;Landroidx/compose/ui/input/pointer/PositionCalculator;)V", "Landroidx/compose/ui/text/input/InputMethodManager;", "p2", "Ljava/util/concurrent/Executor;", "p3", "(Landroid/view/View;Landroidx/compose/ui/input/pointer/PositionCalculator;Landroidx/compose/ui/text/input/InputMethodManager;Ljava/util/concurrent/Executor;)V", "", "FlutterError", "()V", "Landroidx/compose/ui/geometry/Rect;", "IsEnabledMessage", "(Landroidx/compose/ui/geometry/Rect;)V", "Landroidx/compose/ui/text/input/TextInputServiceAndroid$TextInputCommand;", "ColorUtils", "(Landroidx/compose/ui/text/input/TextInputServiceAndroid$TextInputCommand;)V", "IsEnabledMessageCompanion", "Landroidx/compose/ui/text/input/TextFieldValue;", "Landroidx/compose/ui/text/input/ImeOptions;", "Lkotlin/Function1;", "", "Landroidx/compose/ui/text/input/EditCommand;", "Landroidx/compose/ui/text/input/ImeAction;", "(Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/ui/text/input/ImeOptions;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "ColorUtilsCompanion", "(Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/ui/text/input/TextFieldValue;)V", "Landroidx/compose/ui/text/input/OffsetMapping;", "Landroidx/compose/ui/text/TextLayoutResult;", "Landroidx/compose/ui/graphics/Matrix;", "p4", "p5", "(Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/ui/text/input/OffsetMapping;Landroidx/compose/ui/text/TextLayoutResult;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/geometry/Rect;)V", "Landroid/view/inputmethod/BaseInputConnection;", "Lkotlin/Lazy;", "ToggleMessageCompanion", "()Landroid/view/inputmethod/BaseInputConnection;", "Landroidx/compose/ui/text/input/CursorAnchorInfoController;", "Messages_gKt", "Landroidx/compose/ui/text/input/CursorAnchorInfoController;", "", "Z", "Landroid/graphics/Rect;", "ToggleMessage", "Landroid/graphics/Rect;", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "", "Ljava/lang/ref/WeakReference;", "Landroidx/compose/ui/text/input/RecordingInputConnection;", "Ljava/util/List;", "Landroidx/compose/ui/text/input/ImeOptions;", "WakelockPlusApi", "WakelockPlusApiCompanion", "Ljava/util/concurrent/Executor;", "Landroidx/compose/ui/text/input/InputMethodManager;", "WakelockPlusApiCodec", "Lkotlin/jvm/functions/Function1;", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/text/input/TextFieldValue;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/runtime/collection/MutableVector;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/runtime/collection/MutableVector;", "ArtificialStackFrames", "Landroid/view/View;", "()Landroid/view/View;", "TextInputCommand"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextInputServiceAndroid implements PlatformTextInputService {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final View WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public boolean FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public ImeOptions WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public List<WeakReference<RecordingInputConnection>> ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public TextFieldValue WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final CursorAnchorInfoController IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private Rect ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private Runnable ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final InputMethodManager WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private Function1<? super List<? extends EditCommand>, Unit> ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Executor Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final MutableVector<TextInputCommand> ArtificialStackFrames;
    private Function1<? super ImeAction, Unit> WakelockPlusApiCompanioncodec2;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Landroidx/compose/ui/text/input/TextInputServiceAndroid$TextInputCommand;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessageCompanion", "FlutterError", "ColorUtilsCompanion", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    enum TextInputCommand {
        StartInput,
        StopInput,
        ShowKeyboard,
        HideKeyboard
    }

    private TextInputServiceAndroid(View view, PositionCalculator positionCalculator, InputMethodManager inputMethodManager, Executor executor) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = view;
        this.WakelockPlusApiCompanion = inputMethodManager;
        this.Messages_gKt = executor;
        this.ToggleMessage = new Function1<List<? extends EditCommand>, Unit>() { // from class: androidx.compose.ui.text.input.TextInputServiceAndroid$onEditCommand$1
            public final void ColorUtils(List<? extends EditCommand> list) {
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(List<? extends EditCommand> list) {
                ColorUtils(list);
                return Unit.INSTANCE;
            }
        };
        this.WakelockPlusApiCompanioncodec2 = new Function1<ImeAction, Unit>() { // from class: androidx.compose.ui.text.input.TextInputServiceAndroid$onImeActionPerformed$1
            public final void IsEnabledMessage(int i) {
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(ImeAction imeAction) {
                IsEnabledMessage(imeAction.IsEnabledMessage);
                return Unit.INSTANCE;
            }
        };
        TextRange.Companion companion = TextRange.INSTANCE;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new TextFieldValue("", TextRange.Companion.FlutterError(), (TextRange) null, 4, (DefaultConstructorMarker) null);
        ImeOptions.Companion companion2 = ImeOptions.INSTANCE;
        this.WakelockPlusApi = ImeOptions.Companion.FlutterError();
        this.ToggleMessageCompanion = new ArrayList();
        this.IsEnabledMessageCompanion = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<BaseInputConnection>() { // from class: androidx.compose.ui.text.input.TextInputServiceAndroid$baseInputConnection$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final BaseInputConnection invoke() {
                return new BaseInputConnection(this.IsEnabledMessage.getWakelockPlusApiCompanionExternalSyntheticLambda1(), false);
            }

            {
                super(0);
            }
        });
        this.IsEnabledMessage = new CursorAnchorInfoController(positionCalculator, inputMethodManager);
        this.ArtificialStackFrames = new MutableVector<>(new TextInputCommand[16]);
    }

    public /* synthetic */ TextInputServiceAndroid(View view, PositionCalculator positionCalculator, InputMethodManager inputMethodManager, Executor executor, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, positionCalculator, inputMethodManager, (i & 8) != 0 ? TextInputServiceAndroid_androidKt.IsEnabledMessageCompanion(Choreographer.getInstance()) : executor);
    }

    public final BaseInputConnection ToggleMessageCompanion() {
        return (BaseInputConnection) this.IsEnabledMessageCompanion.getValue();
    }

    public TextInputServiceAndroid(View view, PositionCalculator positionCalculator) {
        this(view, positionCalculator, new InputMethodManagerImpl(view), null, 8, null);
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public final void IsEnabledMessageCompanion(TextFieldValue p0, ImeOptions p1, Function1<? super List<? extends EditCommand>, Unit> p2, Function1<? super ImeAction, Unit> p3) {
        this.FlutterError = true;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = p0;
        this.WakelockPlusApi = p1;
        this.ToggleMessage = p2;
        this.WakelockPlusApiCompanioncodec2 = p3;
        ColorUtils(TextInputCommand.StartInput);
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public final void IsEnabledMessage() {
        ColorUtils(TextInputCommand.StartInput);
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public final void ColorUtils() {
        this.FlutterError = false;
        this.ToggleMessage = new Function1<List<? extends EditCommand>, Unit>() { // from class: androidx.compose.ui.text.input.TextInputServiceAndroid$stopInput$1
            public final void ColorUtilsCompanion(List<? extends EditCommand> list) {
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(List<? extends EditCommand> list) {
                ColorUtilsCompanion(list);
                return Unit.INSTANCE;
            }
        };
        this.WakelockPlusApiCompanioncodec2 = new Function1<ImeAction, Unit>() { // from class: androidx.compose.ui.text.input.TextInputServiceAndroid$stopInput$2
            public final void IsEnabledMessage(int i) {
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(ImeAction imeAction) {
                IsEnabledMessage(imeAction.IsEnabledMessage);
                return Unit.INSTANCE;
            }
        };
        this.ColorUtils = null;
        ColorUtils(TextInputCommand.StopInput);
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public final void IsEnabledMessageCompanion() {
        ColorUtils(TextInputCommand.ShowKeyboard);
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public final void FlutterError() {
        ColorUtils(TextInputCommand.HideKeyboard);
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public final void ColorUtilsCompanion(TextFieldValue p0, TextFieldValue p1) {
        boolean z = (TextRange.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda0.getIsEnabledMessage(), p1.getIsEnabledMessage()) && Intrinsics.areEqual(this.WakelockPlusApiCompanionExternalSyntheticLambda0.getIsEnabledMessageCompanion(), p1.getIsEnabledMessageCompanion())) ? false : true;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = p1;
        int size = this.ToggleMessageCompanion.size();
        for (int i = 0; i < size; i++) {
            RecordingInputConnection recordingInputConnection = this.ToggleMessageCompanion.get(i).get();
            if (recordingInputConnection != null) {
                recordingInputConnection.WakelockPlusApiCompanion = p1;
            }
        }
        CursorAnchorInfoController cursorAnchorInfoController = this.IsEnabledMessage;
        cursorAnchorInfoController.ICustomTabsCallback = null;
        cursorAnchorInfoController.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
        cursorAnchorInfoController._BOUNDARY = null;
        cursorAnchorInfoController.WakelockPlusApiCodec = new Function1<Matrix, Unit>() { // from class: androidx.compose.ui.text.input.CursorAnchorInfoController$invalidate$1
            public final void ColorUtilsCompanion(float[] fArr) {
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Matrix matrix) {
                ColorUtilsCompanion(matrix.IsEnabledMessage);
                return Unit.INSTANCE;
            }
        };
        cursorAnchorInfoController.WakelockPlusApiCompanion = null;
        cursorAnchorInfoController.IsEnabledMessageCompanion = null;
        if (Intrinsics.areEqual(p0, p1)) {
            if (z) {
                InputMethodManager inputMethodManager = this.WakelockPlusApiCompanion;
                int iToggleMessageCompanion = TextRange.ToggleMessageCompanion(p1.getIsEnabledMessage());
                int iToggleMessage = TextRange.ToggleMessage(p1.getIsEnabledMessage());
                TextRange isEnabledMessageCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda0.getIsEnabledMessageCompanion();
                int iToggleMessageCompanion2 = isEnabledMessageCompanion != null ? TextRange.ToggleMessageCompanion(isEnabledMessageCompanion.Messages_gKt) : -1;
                TextRange isEnabledMessageCompanion2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0.getIsEnabledMessageCompanion();
                inputMethodManager.FlutterError(iToggleMessageCompanion, iToggleMessage, iToggleMessageCompanion2, isEnabledMessageCompanion2 != null ? TextRange.ToggleMessage(isEnabledMessageCompanion2.Messages_gKt) : -1);
                return;
            }
            return;
        }
        if (p0 == null || (Intrinsics.areEqual(p0.ColorUtilsCompanion.getColorUtils(), p1.ColorUtilsCompanion.getColorUtils()) && (!TextRange.ColorUtils(p0.getIsEnabledMessage(), p1.getIsEnabledMessage()) || Intrinsics.areEqual(p0.getIsEnabledMessageCompanion(), p1.getIsEnabledMessageCompanion())))) {
            int size2 = this.ToggleMessageCompanion.size();
            for (int i2 = 0; i2 < size2; i2++) {
                RecordingInputConnection recordingInputConnection2 = this.ToggleMessageCompanion.get(i2).get();
                if (recordingInputConnection2 != null) {
                    TextFieldValue textFieldValue = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    InputMethodManager inputMethodManager2 = this.WakelockPlusApiCompanion;
                    if (recordingInputConnection2.WakelockPlusApi) {
                        recordingInputConnection2.WakelockPlusApiCompanion = textFieldValue;
                        if (recordingInputConnection2.ToggleMessage) {
                            inputMethodManager2.IsEnabledMessage(recordingInputConnection2.FlutterError, InputState_androidKt.ColorUtils(textFieldValue));
                        }
                        TextRange isEnabledMessageCompanion3 = textFieldValue.getIsEnabledMessageCompanion();
                        int iToggleMessageCompanion3 = isEnabledMessageCompanion3 != null ? TextRange.ToggleMessageCompanion(isEnabledMessageCompanion3.Messages_gKt) : -1;
                        TextRange isEnabledMessageCompanion4 = textFieldValue.getIsEnabledMessageCompanion();
                        inputMethodManager2.FlutterError(TextRange.ToggleMessageCompanion(textFieldValue.getIsEnabledMessage()), TextRange.ToggleMessage(textFieldValue.getIsEnabledMessage()), iToggleMessageCompanion3, isEnabledMessageCompanion4 != null ? TextRange.ToggleMessage(isEnabledMessageCompanion4.Messages_gKt) : -1);
                    }
                }
            }
            return;
        }
        this.WakelockPlusApiCompanion.ColorUtilsCompanion();
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    @Deprecated(message = "This method should not be called, used BringIntoViewRequester instead.")
    public final void IsEnabledMessage(androidx.compose.ui.geometry.Rect p0) {
        Rect rect;
        this.ColorUtils = new Rect(MathKt.roundToInt(p0.getColorUtils()), MathKt.roundToInt(p0.getFlutterError()), MathKt.roundToInt(p0.getIsEnabledMessageCompanion()), MathKt.roundToInt(p0.getIsEnabledMessage()));
        if (!this.ToggleMessageCompanion.isEmpty() || (rect = this.ColorUtils) == null) {
            return;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.requestRectangleOnScreen(new Rect(rect));
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public final void IsEnabledMessageCompanion(TextFieldValue p0, OffsetMapping p1, TextLayoutResult p2, Function1<? super Matrix, Unit> p3, androidx.compose.ui.geometry.Rect p4, androidx.compose.ui.geometry.Rect p5) {
        CursorAnchorInfoController cursorAnchorInfoController = this.IsEnabledMessage;
        cursorAnchorInfoController.ICustomTabsCallback = p0;
        cursorAnchorInfoController.WakelockPlusApiCompanionExternalSyntheticLambda1 = p1;
        cursorAnchorInfoController._BOUNDARY = p2;
        cursorAnchorInfoController.WakelockPlusApiCodec = p3;
        cursorAnchorInfoController.WakelockPlusApiCompanion = p4;
        cursorAnchorInfoController.IsEnabledMessageCompanion = p5;
        if (cursorAnchorInfoController.ColorUtilsCompanion || cursorAnchorInfoController.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            cursorAnchorInfoController.ColorUtilsCompanion();
        }
    }

    private final void ColorUtils(TextInputCommand p0) {
        this.ArtificialStackFrames.FlutterError(p0);
        if (this.ColorUtilsCompanion == null) {
            Runnable runnable = new Runnable() { // from class: androidx.compose.ui.text.input.TextInputServiceAndroid$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    TextInputServiceAndroid.ColorUtilsCompanion(this.FlutterError);
                }
            };
            this.Messages_gKt.execute(runnable);
            this.ColorUtilsCompanion = runnable;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r6v3, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r6v4, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r6v5, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r6v6, types: [T, java.lang.Boolean] */
    public static /* synthetic */ void ColorUtilsCompanion(TextInputServiceAndroid textInputServiceAndroid) {
        textInputServiceAndroid.ColorUtilsCompanion = null;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        MutableVector<TextInputCommand> mutableVector = textInputServiceAndroid.ArtificialStackFrames;
        int i = mutableVector.ColorUtils;
        if (i > 0) {
            TextInputCommand[] textInputCommandArr = mutableVector.IsEnabledMessage;
            int i2 = 0;
            do {
                TextInputCommand textInputCommand = textInputCommandArr[i2];
                int i3 = WhenMappings.$EnumSwitchMapping$0[textInputCommand.ordinal()];
                if (i3 == 1) {
                    objectRef.element = Boolean.TRUE;
                    objectRef2.element = Boolean.TRUE;
                } else if (i3 == 2) {
                    objectRef.element = Boolean.FALSE;
                    objectRef2.element = Boolean.FALSE;
                } else if ((i3 == 3 || i3 == 4) && !Intrinsics.areEqual(objectRef.element, Boolean.FALSE)) {
                    objectRef2.element = Boolean.valueOf(textInputCommand == TextInputCommand.ShowKeyboard);
                }
                i2++;
            } while (i2 < i);
        }
        textInputServiceAndroid.ArtificialStackFrames.FlutterError();
        if (Intrinsics.areEqual(objectRef.element, Boolean.TRUE)) {
            textInputServiceAndroid.WakelockPlusApiCompanion.ColorUtilsCompanion();
        }
        Boolean bool = (Boolean) objectRef2.element;
        if (bool != null) {
            if (bool.booleanValue()) {
                textInputServiceAndroid.WakelockPlusApiCompanion.FlutterError();
            } else {
                textInputServiceAndroid.WakelockPlusApiCompanion.ColorUtils();
            }
        }
        if (Intrinsics.areEqual(objectRef.element, Boolean.FALSE)) {
            textInputServiceAndroid.WakelockPlusApiCompanion.ColorUtilsCompanion();
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TextInputCommand.values().length];
            try {
                iArr[TextInputCommand.StartInput.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TextInputCommand.StopInput.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TextInputCommand.ShowKeyboard.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TextInputCommand.HideKeyboard.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final View getWakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }
}
