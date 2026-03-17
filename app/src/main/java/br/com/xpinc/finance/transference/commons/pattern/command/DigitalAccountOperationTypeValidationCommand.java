package br.com.xpinc.finance.transference.commons.pattern.command;

import br.com.xpinc.finance.transference.commons.model.InputTransferenceValue;
import br.com.xpinc.finance.transference.commons.model.OperationType;
import br.com.xpinc.finance.transference.commons.pattern.strategy.DigitalAccountRequestInputTransferenceValueValidationStrategy;
import br.com.xpinc.finance.transference.commons.pattern.strategy.SchedulingInputTransferenceValueValidationStrategy;
import br.com.xpinc.finance.transference.commons.pattern.strategy.model.ValueException;
import io.reactivex.Single;
import io.reactivex.internal.operators.observable.ObservableMap;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0007\u0010\fR\u001b\u0010\u0007\u001a\u00020\r8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u000e\u001a\u00020\u00128CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u000e\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/finance/transference/commons/pattern/command/DigitalAccountOperationTypeValidationCommand;", "Lbr/com/xpinc/finance/transference/commons/pattern/command/IDigitalAccountOperationTypeValidationCommand;", "<init>", "()V", "", "p0", "Lbr/com/xpinc/finance/transference/commons/pattern/command/IOperationTypeValidationCommand;", "ColorUtilsCompanion", "(D)Lbr/com/xpinc/finance/transference/commons/pattern/command/IOperationTypeValidationCommand;", "Lbr/com/xpinc/finance/transference/commons/model/InputTransferenceValue;", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/commons/model/OperationType;", "(Lbr/com/xpinc/finance/transference/commons/model/InputTransferenceValue;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/commons/pattern/strategy/DigitalAccountRequestInputTransferenceValueValidationStrategy;", "FlutterError", "Lkotlin/Lazy;", "ColorUtils", "()Lbr/com/xpinc/finance/transference/commons/pattern/strategy/DigitalAccountRequestInputTransferenceValueValidationStrategy;", "Lbr/com/xpinc/finance/transference/commons/pattern/strategy/SchedulingInputTransferenceValueValidationStrategy;", "()Lbr/com/xpinc/finance/transference/commons/pattern/strategy/SchedulingInputTransferenceValueValidationStrategy;", "IsEnabledMessage", "D"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountOperationTypeValidationCommand implements IDigitalAccountOperationTypeValidationCommand {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    public double IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.commons.pattern.command.DigitalAccountOperationTypeValidationCommand$$ExternalSyntheticLambda0
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 101;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            DigitalAccountRequestInputTransferenceValueValidationStrategy digitalAccountRequestInputTransferenceValueValidationStrategyIsEnabledMessage = DigitalAccountOperationTypeValidationCommand.IsEnabledMessage();
            int i4 = IsEnabledMessageCompanion + 123;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return digitalAccountRequestInputTransferenceValueValidationStrategyIsEnabledMessage;
        }
    });

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.commons.pattern.command.DigitalAccountOperationTypeValidationCommand$$ExternalSyntheticLambda1
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 81;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return DigitalAccountOperationTypeValidationCommand.IsEnabledMessageCompanion();
            }
            DigitalAccountOperationTypeValidationCommand.IsEnabledMessageCompanion();
            throw null;
        }
    });

    @Inject
    public DigitalAccountOperationTypeValidationCommand() {
    }

    private final DigitalAccountRequestInputTransferenceValueValidationStrategy ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountRequestInputTransferenceValueValidationStrategy digitalAccountRequestInputTransferenceValueValidationStrategy = (DigitalAccountRequestInputTransferenceValueValidationStrategy) this.ColorUtilsCompanion.getValue();
        int i4 = IsEnabledMessageCompanion + 53;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return digitalAccountRequestInputTransferenceValueValidationStrategy;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final DigitalAccountRequestInputTransferenceValueValidationStrategy ColorUtilsCompanion() {
        int i = 2 % 2;
        DigitalAccountRequestInputTransferenceValueValidationStrategy digitalAccountRequestInputTransferenceValueValidationStrategy = new DigitalAccountRequestInputTransferenceValueValidationStrategy();
        int i2 = ColorUtils + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountRequestInputTransferenceValueValidationStrategy;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        DigitalAccountOperationTypeValidationCommand digitalAccountOperationTypeValidationCommand = (DigitalAccountOperationTypeValidationCommand) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SchedulingInputTransferenceValueValidationStrategy schedulingInputTransferenceValueValidationStrategy = (SchedulingInputTransferenceValueValidationStrategy) digitalAccountOperationTypeValidationCommand.FlutterError.getValue();
        int i4 = IsEnabledMessageCompanion + 107;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 22 / 0;
        }
        return schedulingInputTransferenceValueValidationStrategy;
    }

    @Override // br.com.xpinc.finance.transference.commons.pattern.command.IDigitalAccountOperationTypeValidationCommand
    public final IOperationTypeValidationCommand ColorUtilsCompanion(double p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage = p0;
            return this;
        }
        this.IsEnabledMessage = p0;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.commons.pattern.command.IOperationTypeValidationCommand
    public final Single<OperationType> ColorUtilsCompanion(final InputTransferenceValue p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<OperationType> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.transference.commons.pattern.command.DigitalAccountOperationTypeValidationCommand$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() throws ValueException {
                int i2 = 2 % 2;
                int i3 = FlutterError + 87;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    DigitalAccountOperationTypeValidationCommand.IsEnabledMessage(p0, this);
                    throw null;
                }
                OperationType operationTypeIsEnabledMessage = DigitalAccountOperationTypeValidationCommand.IsEnabledMessage(p0, this);
                int i4 = FlutterError + 21;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 53 / 0;
                }
                return operationTypeIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 64 / 0;
        }
        return singleFromCallable;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0034, code lost:
    
        if ((r1 % 2) != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        r4 = io.reactivex.internal.operators.observable.ObservableMap.ColorUtils();
        r1 = (br.com.xpinc.finance.transference.commons.pattern.strategy.SchedulingInputTransferenceValueValidationStrategy) IsEnabledMessageCompanion(io.reactivex.internal.operators.observable.ObservableMap.ColorUtils(), r4, -210954801, io.reactivex.internal.operators.observable.ObservableMap.ColorUtils(), new java.lang.Object[]{r11}, 210954802, io.reactivex.internal.operators.observable.ObservableMap.ColorUtils());
        r10 = br.com.xpinc.finance.transference.commons.pattern.strategy.SchedulingInputTransferenceValueValidationStrategy.IsEnabledMessageCompanion(r10, r11.IsEnabledMessage);
        r11 = 80 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0060, code lost:
    
        r1 = io.reactivex.internal.operators.observable.ObservableMap.ColorUtils();
        r0 = (br.com.xpinc.finance.transference.commons.pattern.strategy.SchedulingInputTransferenceValueValidationStrategy) IsEnabledMessageCompanion(io.reactivex.internal.operators.observable.ObservableMap.ColorUtils(), r1, -210954801, io.reactivex.internal.operators.observable.ObservableMap.ColorUtils(), new java.lang.Object[]{r11}, 210954802, io.reactivex.internal.operators.observable.ObservableMap.ColorUtils());
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0087, code lost:
    
        if (r1 != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0089, code lost:
    
        r1 = br.com.xpinc.finance.transference.commons.pattern.command.DigitalAccountOperationTypeValidationCommand.IsEnabledMessageCompanion + 123;
        br.com.xpinc.finance.transference.commons.pattern.command.DigitalAccountOperationTypeValidationCommand.ColorUtils = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0092, code lost:
    
        if ((r1 % 2) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x009e, code lost:
    
        return r11.ColorUtils().ColorUtilsCompanion(r10, r11.IsEnabledMessage);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x009f, code lost:
    
        r11.ColorUtils().ColorUtilsCompanion(r10, r11.IsEnabledMessage);
        r10 = null;
        r10.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00ac, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b2, code lost:
    
        throw new kotlin.NoWhenBranchMatchedException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:?, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:?, code lost:
    
        return br.com.xpinc.finance.transference.commons.pattern.strategy.SchedulingInputTransferenceValueValidationStrategy.IsEnabledMessageCompanion(r10, r11.IsEnabledMessage);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001b, code lost:
    
        if (r1 == true) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
    
        if (r1 == true) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002a, code lost:
    
        r1 = br.com.xpinc.finance.transference.commons.pattern.command.DigitalAccountOperationTypeValidationCommand.IsEnabledMessageCompanion + 21;
        br.com.xpinc.finance.transference.commons.pattern.command.DigitalAccountOperationTypeValidationCommand.ColorUtils = r1 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final br.com.xpinc.finance.transference.commons.model.OperationType ColorUtils(br.com.xpinc.finance.transference.commons.model.InputTransferenceValue r10, br.com.xpinc.finance.transference.commons.pattern.command.DigitalAccountOperationTypeValidationCommand r11) throws br.com.xpinc.finance.transference.commons.pattern.strategy.model.ValueException {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.commons.pattern.command.DigitalAccountOperationTypeValidationCommand.ColorUtils
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.commons.pattern.command.DigitalAccountOperationTypeValidationCommand.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 1
            java.lang.String r3 = ""
            if (r1 == 0) goto L1e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            boolean r1 = r10.isDateToggleEnabled()
            if (r1 != r2) goto L87
            goto L2a
        L1e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            boolean r1 = r10.isDateToggleEnabled()
            if (r1 != r2) goto L87
        L2a:
            int r1 = br.com.xpinc.finance.transference.commons.pattern.command.DigitalAccountOperationTypeValidationCommand.IsEnabledMessageCompanion
            int r1 = r1 + 21
            int r3 = r1 % 128
            br.com.xpinc.finance.transference.commons.pattern.command.DigitalAccountOperationTypeValidationCommand.ColorUtils = r3
            int r1 = r1 % r0
            r0 = 0
            if (r1 != 0) goto L60
            java.lang.Object[] r7 = new java.lang.Object[r2]
            r7[r0] = r11
            int r4 = io.reactivex.internal.operators.observable.ObservableMap.ColorUtils()
            int r3 = io.reactivex.internal.operators.observable.ObservableMap.ColorUtils()
            int r9 = io.reactivex.internal.operators.observable.ObservableMap.ColorUtils()
            int r6 = io.reactivex.internal.operators.observable.ObservableMap.ColorUtils()
            r8 = 210954802(0xc92ea32, float:2.2635813E-31)
            r5 = -210954801(0xfffffffff36d15cf, float:-1.8783824E31)
            java.lang.Object r1 = IsEnabledMessageCompanion(r3, r4, r5, r6, r7, r8, r9)
            br.com.xpinc.finance.transference.commons.pattern.strategy.SchedulingInputTransferenceValueValidationStrategy r1 = (br.com.xpinc.finance.transference.commons.pattern.strategy.SchedulingInputTransferenceValueValidationStrategy) r1
            double r1 = r11.IsEnabledMessage
            br.com.xpinc.finance.transference.commons.model.OperationType r10 = br.com.xpinc.finance.transference.commons.pattern.strategy.SchedulingInputTransferenceValueValidationStrategy.IsEnabledMessageCompanion(r10, r1)
            r11 = 80
            int r11 = r11 / r0
            goto L9e
        L60:
            java.lang.Object[] r4 = new java.lang.Object[r2]
            r4[r0] = r11
            int r1 = io.reactivex.internal.operators.observable.ObservableMap.ColorUtils()
            int r0 = io.reactivex.internal.operators.observable.ObservableMap.ColorUtils()
            int r6 = io.reactivex.internal.operators.observable.ObservableMap.ColorUtils()
            int r3 = io.reactivex.internal.operators.observable.ObservableMap.ColorUtils()
            r5 = 210954802(0xc92ea32, float:2.2635813E-31)
            r2 = -210954801(0xfffffffff36d15cf, float:-1.8783824E31)
            java.lang.Object r0 = IsEnabledMessageCompanion(r0, r1, r2, r3, r4, r5, r6)
            br.com.xpinc.finance.transference.commons.pattern.strategy.SchedulingInputTransferenceValueValidationStrategy r0 = (br.com.xpinc.finance.transference.commons.pattern.strategy.SchedulingInputTransferenceValueValidationStrategy) r0
            double r0 = r11.IsEnabledMessage
            br.com.xpinc.finance.transference.commons.model.OperationType r10 = br.com.xpinc.finance.transference.commons.pattern.strategy.SchedulingInputTransferenceValueValidationStrategy.IsEnabledMessageCompanion(r10, r0)
            goto L9e
        L87:
            if (r1 != 0) goto Lad
            int r1 = br.com.xpinc.finance.transference.commons.pattern.command.DigitalAccountOperationTypeValidationCommand.IsEnabledMessageCompanion
            int r1 = r1 + 123
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.commons.pattern.command.DigitalAccountOperationTypeValidationCommand.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L9f
            br.com.xpinc.finance.transference.commons.pattern.strategy.DigitalAccountRequestInputTransferenceValueValidationStrategy r0 = r11.ColorUtils()
            double r1 = r11.IsEnabledMessage
            br.com.xpinc.finance.transference.commons.model.OperationType r10 = r0.ColorUtilsCompanion(r10, r1)
        L9e:
            return r10
        L9f:
            br.com.xpinc.finance.transference.commons.pattern.strategy.DigitalAccountRequestInputTransferenceValueValidationStrategy r0 = r11.ColorUtils()
            double r1 = r11.IsEnabledMessage
            r0.ColorUtilsCompanion(r10, r1)
            r10 = 0
            r10.hashCode()
            throw r10
        Lad:
            kotlin.NoWhenBranchMatchedException r10 = new kotlin.NoWhenBranchMatchedException
            r10.<init>()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.commons.pattern.command.DigitalAccountOperationTypeValidationCommand.ColorUtils(br.com.xpinc.finance.transference.commons.model.InputTransferenceValue, br.com.xpinc.finance.transference.commons.pattern.command.DigitalAccountOperationTypeValidationCommand):br.com.xpinc.finance.transference.commons.model.OperationType");
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~((~i2) | i5 | i3);
        int i8 = i2 | i5 | i3;
        int i9 = (~((~i5) | (~i3))) | i7;
        int i10 = i5 + i3 + i + (1512347918 * i6) + (2033855975 * i4);
        int i11 = i10 * i10;
        int i12 = ((i5 * 1295388527) - 26148864) + (1295388527 * i3) + (2139102940 * i7) + (i8 * 1077932178) + (1077932178 * i9) + ((-1921646592) * i) + (1114898432 * i6) + (1668939776 * i4) + (346619904 * i11);
        int i13 = ((i5 * 1848112433) - 751391395) + (i3 * 1848112433) + (i7 * (-92)) + (i8 * 46) + (i9 * 46) + (i * 1848112479) + (i6 * (-818859470)) + (i4 * (-357164103)) + (i11 * 1740046336);
        if (i12 + (i13 * i13 * 1721171968) == 1) {
            return IsEnabledMessage(objArr);
        }
        int i14 = 2 % 2;
        SchedulingInputTransferenceValueValidationStrategy schedulingInputTransferenceValueValidationStrategy = new SchedulingInputTransferenceValueValidationStrategy();
        int i15 = ColorUtils + 83;
        IsEnabledMessageCompanion = i15 % 128;
        int i16 = i15 % 2;
        return schedulingInputTransferenceValueValidationStrategy;
    }

    private static final SchedulingInputTransferenceValueValidationStrategy WakelockPlusApiCompanion() {
        int iColorUtils = ObservableMap.ColorUtils();
        int iColorUtils2 = ObservableMap.ColorUtils();
        int iColorUtils3 = ObservableMap.ColorUtils();
        return (SchedulingInputTransferenceValueValidationStrategy) IsEnabledMessageCompanion(iColorUtils2, iColorUtils, 803527992, ObservableMap.ColorUtils(), new Object[0], -803527992, iColorUtils3);
    }

    private final SchedulingInputTransferenceValueValidationStrategy FlutterError() {
        Object[] objArr = {this};
        return (SchedulingInputTransferenceValueValidationStrategy) IsEnabledMessageCompanion(ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -210954801, ObservableMap.ColorUtils(), objArr, 210954802, ObservableMap.ColorUtils());
    }

    public static /* synthetic */ OperationType IsEnabledMessage(InputTransferenceValue inputTransferenceValue, DigitalAccountOperationTypeValidationCommand digitalAccountOperationTypeValidationCommand) throws ValueException {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(inputTransferenceValue, digitalAccountOperationTypeValidationCommand);
        }
        ColorUtils(inputTransferenceValue, digitalAccountOperationTypeValidationCommand);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ DigitalAccountRequestInputTransferenceValueValidationStrategy IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountRequestInputTransferenceValueValidationStrategy digitalAccountRequestInputTransferenceValueValidationStrategyColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 103;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 56 / 0;
        }
        return digitalAccountRequestInputTransferenceValueValidationStrategyColorUtilsCompanion;
    }

    public static /* synthetic */ SchedulingInputTransferenceValueValidationStrategy IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = ObservableMap.ColorUtils();
        int iColorUtils2 = ObservableMap.ColorUtils();
        int iColorUtils3 = ObservableMap.ColorUtils();
        SchedulingInputTransferenceValueValidationStrategy schedulingInputTransferenceValueValidationStrategy = (SchedulingInputTransferenceValueValidationStrategy) IsEnabledMessageCompanion(iColorUtils2, iColorUtils, 803527992, ObservableMap.ColorUtils(), new Object[0], -803527992, iColorUtils3);
        int i4 = IsEnabledMessageCompanion + 59;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return schedulingInputTransferenceValueValidationStrategy;
        }
        throw null;
    }
}
