package br.com.xpinc.stock.trading.order.presentation.model.mapper;

import android.graphics.Color;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.common.base.Ascii;
import com.samsung.android.sdk.samsungpay.v2.card.Card;
import com.xpinc.soma.core.R;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o.ArtificialStackFrames;
import o.ICustomTabsService;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\bH\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJ"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/model/mapper/StockTradingPushStatusColor;", "", "", "id", "<init>", "(Ljava/lang/String;II)V", "getColor", "()I", "I", "Companion", "DEFAULT", "ALTERED", "APPROVED", "CANCELED", "CREATED", "ENABLED", "ENTRY_CANCELED", "ENTRY_COMPLETED", "ENTRY_EXPIRED", "ENTRY_LONG", "ENTRY_PARTIAL", "ENTRY_REJECTED", "ENTRY_SENT", "ENTRY_SHORT", "ENTRY_UNPAIRED", "ENTRY_WAITING", "EXECUTED", "EXIT_ALTERED", "EXIT_CANCELED", "EXIT_DISMOUNT_COMPLETE", "EXIT_DISMOUNT_LONG", "EXIT_DISMOUNT_REJECTED", "EXIT_DISMOUNT_SENT", "EXIT_DISMOUNT_SHORT", "EXIT_DISMOUNT_UNPAIRED", "EXIT_GAIN", "EXIT_GAIN_COMPLETE", "EXIT_GAIN_LONG", "EXIT_GAIN_PARTIAL", "EXIT_GAIN_REJECTED", "EXIT_GAIN_SENT", "EXIT_GAIN_SHORT", "EXIT_GAIN_UNPAIRED", "EXIT_LOSS", "EXIT_LOSS_COMPLETE", "EXIT_LOSS_LONG", "EXIT_LOSS_PARTIAL", "EXIT_LOSS_REJECTED", "EXIT_LOSS_SENT", "EXIT_LOSS_SHORT", "EXIT_LOSS_UNPAIRED", "EXIT_WAITING", Card.EXPIRED, "FINISHED", "FIRST_EXIT_WAITING", "GAIN_PARCIAL", "GAIN_REJECTED", "GAIN_SENT", "LOSS_PARTIAL", "LOSS_REJECTED", "LOSS_SENT", "OK", "PANIC", "PARTIAL_EXECUTED", "PARTIAL_GAIN_PARTIAL", "PARTIAL_GAIN_REJECTED", "PARTIAL_GAIN_SENT", "REJECTED", "SECOND_EXIT_WAITING", "SENT", "STARTED", "VALIDATE_SUITABILITY", "VOIDED", "WAITING", "WAITING_CONFIRMATION"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingPushStatusColor {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StockTradingPushStatusColor[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final int id;
    public static final StockTradingPushStatusColor DEFAULT = new StockTradingPushStatusColor("DEFAULT", 0, -1);
    public static final StockTradingPushStatusColor ALTERED = new StockTradingPushStatusColor("ALTERED", 1, 0);
    public static final StockTradingPushStatusColor APPROVED = new StockTradingPushStatusColor("APPROVED", 2, 1);
    public static final StockTradingPushStatusColor CANCELED = new StockTradingPushStatusColor("CANCELED", 3, 2);
    public static final StockTradingPushStatusColor CREATED = new StockTradingPushStatusColor("CREATED", 4, 3);
    public static final StockTradingPushStatusColor ENABLED = new StockTradingPushStatusColor("ENABLED", 5, 4);
    public static final StockTradingPushStatusColor ENTRY_CANCELED = new StockTradingPushStatusColor("ENTRY_CANCELED", 6, 5);
    public static final StockTradingPushStatusColor ENTRY_COMPLETED = new StockTradingPushStatusColor("ENTRY_COMPLETED", 7, 6);
    public static final StockTradingPushStatusColor ENTRY_EXPIRED = new StockTradingPushStatusColor("ENTRY_EXPIRED", 8, 7);
    public static final StockTradingPushStatusColor ENTRY_LONG = new StockTradingPushStatusColor("ENTRY_LONG", 9, 8);
    public static final StockTradingPushStatusColor ENTRY_PARTIAL = new StockTradingPushStatusColor("ENTRY_PARTIAL", 10, 9);
    public static final StockTradingPushStatusColor ENTRY_REJECTED = new StockTradingPushStatusColor("ENTRY_REJECTED", 11, 10);
    public static final StockTradingPushStatusColor ENTRY_SENT = new StockTradingPushStatusColor("ENTRY_SENT", 12, 11);
    public static final StockTradingPushStatusColor ENTRY_SHORT = new StockTradingPushStatusColor("ENTRY_SHORT", 13, 12);
    public static final StockTradingPushStatusColor ENTRY_UNPAIRED = new StockTradingPushStatusColor("ENTRY_UNPAIRED", 14, 13);
    public static final StockTradingPushStatusColor ENTRY_WAITING = new StockTradingPushStatusColor("ENTRY_WAITING", 15, 14);
    public static final StockTradingPushStatusColor EXECUTED = new StockTradingPushStatusColor("EXECUTED", 16, 15);
    public static final StockTradingPushStatusColor EXIT_ALTERED = new StockTradingPushStatusColor("EXIT_ALTERED", 17, 16);
    public static final StockTradingPushStatusColor EXIT_CANCELED = new StockTradingPushStatusColor("EXIT_CANCELED", 18, 17);
    public static final StockTradingPushStatusColor EXIT_DISMOUNT_COMPLETE = new StockTradingPushStatusColor("EXIT_DISMOUNT_COMPLETE", 19, 18);
    public static final StockTradingPushStatusColor EXIT_DISMOUNT_LONG = new StockTradingPushStatusColor("EXIT_DISMOUNT_LONG", 20, 19);
    public static final StockTradingPushStatusColor EXIT_DISMOUNT_REJECTED = new StockTradingPushStatusColor("EXIT_DISMOUNT_REJECTED", 21, 20);
    public static final StockTradingPushStatusColor EXIT_DISMOUNT_SENT = new StockTradingPushStatusColor("EXIT_DISMOUNT_SENT", 22, 21);
    public static final StockTradingPushStatusColor EXIT_DISMOUNT_SHORT = new StockTradingPushStatusColor("EXIT_DISMOUNT_SHORT", 23, 22);
    public static final StockTradingPushStatusColor EXIT_DISMOUNT_UNPAIRED = new StockTradingPushStatusColor("EXIT_DISMOUNT_UNPAIRED", 24, 23);
    public static final StockTradingPushStatusColor EXIT_GAIN = new StockTradingPushStatusColor("EXIT_GAIN", 25, 24);
    public static final StockTradingPushStatusColor EXIT_GAIN_COMPLETE = new StockTradingPushStatusColor("EXIT_GAIN_COMPLETE", 26, 25);
    public static final StockTradingPushStatusColor EXIT_GAIN_LONG = new StockTradingPushStatusColor("EXIT_GAIN_LONG", 27, 26);
    public static final StockTradingPushStatusColor EXIT_GAIN_PARTIAL = new StockTradingPushStatusColor("EXIT_GAIN_PARTIAL", 28, 27);
    public static final StockTradingPushStatusColor EXIT_GAIN_REJECTED = new StockTradingPushStatusColor("EXIT_GAIN_REJECTED", 29, 28);
    public static final StockTradingPushStatusColor EXIT_GAIN_SENT = new StockTradingPushStatusColor("EXIT_GAIN_SENT", 30, 29);
    public static final StockTradingPushStatusColor EXIT_GAIN_SHORT = new StockTradingPushStatusColor("EXIT_GAIN_SHORT", 31, 30);
    public static final StockTradingPushStatusColor EXIT_GAIN_UNPAIRED = new StockTradingPushStatusColor("EXIT_GAIN_UNPAIRED", 32, 31);
    public static final StockTradingPushStatusColor EXIT_LOSS = new StockTradingPushStatusColor("EXIT_LOSS", 33, 32);
    public static final StockTradingPushStatusColor EXIT_LOSS_COMPLETE = new StockTradingPushStatusColor("EXIT_LOSS_COMPLETE", 34, 33);
    public static final StockTradingPushStatusColor EXIT_LOSS_LONG = new StockTradingPushStatusColor("EXIT_LOSS_LONG", 35, 34);
    public static final StockTradingPushStatusColor EXIT_LOSS_PARTIAL = new StockTradingPushStatusColor("EXIT_LOSS_PARTIAL", 36, 35);
    public static final StockTradingPushStatusColor EXIT_LOSS_REJECTED = new StockTradingPushStatusColor("EXIT_LOSS_REJECTED", 37, 36);
    public static final StockTradingPushStatusColor EXIT_LOSS_SENT = new StockTradingPushStatusColor("EXIT_LOSS_SENT", 38, 37);
    public static final StockTradingPushStatusColor EXIT_LOSS_SHORT = new StockTradingPushStatusColor("EXIT_LOSS_SHORT", 39, 38);
    public static final StockTradingPushStatusColor EXIT_LOSS_UNPAIRED = new StockTradingPushStatusColor("EXIT_LOSS_UNPAIRED", 40, 39);
    public static final StockTradingPushStatusColor EXIT_WAITING = new StockTradingPushStatusColor("EXIT_WAITING", 41, 40);
    public static final StockTradingPushStatusColor EXPIRED = new StockTradingPushStatusColor(Card.EXPIRED, 42, 41);
    public static final StockTradingPushStatusColor FINISHED = new StockTradingPushStatusColor("FINISHED", 43, 42);
    public static final StockTradingPushStatusColor FIRST_EXIT_WAITING = new StockTradingPushStatusColor("FIRST_EXIT_WAITING", 44, 43);
    public static final StockTradingPushStatusColor GAIN_PARCIAL = new StockTradingPushStatusColor("GAIN_PARCIAL", 45, 44);
    public static final StockTradingPushStatusColor GAIN_REJECTED = new StockTradingPushStatusColor("GAIN_REJECTED", 46, 45);
    public static final StockTradingPushStatusColor GAIN_SENT = new StockTradingPushStatusColor("GAIN_SENT", 47, 46);
    public static final StockTradingPushStatusColor LOSS_PARTIAL = new StockTradingPushStatusColor("LOSS_PARTIAL", 48, 47);
    public static final StockTradingPushStatusColor LOSS_REJECTED = new StockTradingPushStatusColor("LOSS_REJECTED", 49, 48);
    public static final StockTradingPushStatusColor LOSS_SENT = new StockTradingPushStatusColor("LOSS_SENT", 50, 49);
    public static final StockTradingPushStatusColor OK = new StockTradingPushStatusColor("OK", 51, 50);
    public static final StockTradingPushStatusColor PANIC = new StockTradingPushStatusColor("PANIC", 52, 51);
    public static final StockTradingPushStatusColor PARTIAL_EXECUTED = new StockTradingPushStatusColor("PARTIAL_EXECUTED", 53, 52);
    public static final StockTradingPushStatusColor PARTIAL_GAIN_PARTIAL = new StockTradingPushStatusColor("PARTIAL_GAIN_PARTIAL", 54, 53);
    public static final StockTradingPushStatusColor PARTIAL_GAIN_REJECTED = new StockTradingPushStatusColor("PARTIAL_GAIN_REJECTED", 55, 54);
    public static final StockTradingPushStatusColor PARTIAL_GAIN_SENT = new StockTradingPushStatusColor("PARTIAL_GAIN_SENT", 56, 55);
    public static final StockTradingPushStatusColor REJECTED = new StockTradingPushStatusColor("REJECTED", 57, 56);
    public static final StockTradingPushStatusColor SECOND_EXIT_WAITING = new StockTradingPushStatusColor("SECOND_EXIT_WAITING", 58, 57);
    public static final StockTradingPushStatusColor SENT = new StockTradingPushStatusColor("SENT", 59, 58);
    public static final StockTradingPushStatusColor STARTED = new StockTradingPushStatusColor("STARTED", 60, 59);
    public static final StockTradingPushStatusColor VALIDATE_SUITABILITY = new StockTradingPushStatusColor("VALIDATE_SUITABILITY", 61, 60);
    public static final StockTradingPushStatusColor VOIDED = new StockTradingPushStatusColor("VOIDED", 62, 61);
    public static final StockTradingPushStatusColor WAITING = new StockTradingPushStatusColor("WAITING", 63, 62);
    public static final StockTradingPushStatusColor WAITING_CONFIRMATION = new StockTradingPushStatusColor("WAITING_CONFIRMATION", 64, 63);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/model/mapper/StockTradingPushStatusColor$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/stock/trading/order/presentation/model/mapper/StockTradingPushStatusColor;", "FlutterError", "(I)Lbr/com/xpinc/stock/trading/order/presentation/model/mapper/StockTradingPushStatusColor;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static long FlutterError;
        private static char[] IsEnabledMessageCompanion;
        private static final byte[] $$c = {118, 116, 82, -64};
        private static final int $$d = 39;
        private static int $10 = 0;
        private static int $11 = 1;
        private static final byte[] $$a = {118, 16, -114, Ascii.SO, Ascii.DC2, 9, 2, -18, 10};
        private static final int $$b = 49;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private static String $$e(byte b, int i, byte b2) {
            int i2 = 3 - (i * 4);
            int i3 = (b * 3) + 98;
            byte[] bArr = $$c;
            int i4 = b2 * 4;
            byte[] bArr2 = new byte[1 - i4];
            int i5 = 0 - i4;
            int i6 = -1;
            if (bArr == null) {
                i3 += -i2;
                i2 = i2;
                i6 = -1;
            }
            while (true) {
                int i7 = i6 + 1;
                bArr2[i7] = (byte) i3;
                if (i7 == i5) {
                    return new String(bArr2, 0);
                }
                int i8 = i2 + 1;
                i3 += -bArr[i8];
                i2 = i8;
                i6 = i7;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002e). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static void b(int r6, byte r7, int r8, java.lang.Object[] r9) {
            /*
                int r8 = r8 * 32
                int r8 = r8 + 82
                int r7 = r7 + 4
                int r0 = 4 - r6
                byte[] r1 = br.com.xpinc.stock.trading.order.presentation.model.mapper.StockTradingPushStatusColor.Companion.$$a
                byte[] r0 = new byte[r0]
                int r6 = 3 - r6
                r2 = 0
                if (r1 != 0) goto L15
                r3 = r6
                r8 = r7
                r4 = r2
                goto L2e
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r8
                r0[r3] = r4
                if (r3 != r6) goto L23
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                r9[r2] = r6
                return
            L23:
                int r7 = r7 + 1
                int r3 = r3 + 1
                r4 = r1[r7]
                r5 = r8
                r8 = r7
                r7 = r4
                r4 = r3
                r3 = r5
            L2e:
                int r7 = -r7
                int r3 = r3 + r7
                int r7 = r3 + 5
                r3 = r4
                r5 = r8
                r8 = r7
                r7 = r5
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.order.presentation.model.mapper.StockTradingPushStatusColor.Companion.b(int, byte, int, java.lang.Object[]):void");
        }

        private static void a(int i, int i2, char c, Object[] objArr) throws Throwable {
            int i3 = 2 % 2;
            ArtificialStackFrames artificialStackFrames = new ArtificialStackFrames();
            long[] jArr = new long[i];
            artificialStackFrames.IsEnabledMessage = 0;
            while (artificialStackFrames.IsEnabledMessage < i) {
                int i4 = $10 + 65;
                $11 = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = artificialStackFrames.IsEnabledMessage;
                    try {
                        Object[] objArr2 = {Integer.valueOf(IsEnabledMessageCompanion[i2 >> i5])};
                        Object objColorUtils = ICustomTabsService.ColorUtils(749395485);
                        if (objColorUtils == null) {
                            char longPressTimeout = (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 46918);
                            int packedPositionType = 1682 - ExpandableListView.getPackedPositionType(0L);
                            int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0) + 34;
                            byte b = (byte) ($$d & 1);
                            byte b2 = (byte) (b - 1);
                            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(longPressTimeout, packedPositionType, iIndexOf, -686210087, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                        }
                        Object[] objArr3 = {Long.valueOf(((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue()), Long.valueOf(i5), Long.valueOf(FlutterError), Integer.valueOf(c)};
                        Object objColorUtils2 = ICustomTabsService.ColorUtils(1912295340);
                        if (objColorUtils2 == null) {
                            byte b3 = (byte) 0;
                            byte b4 = b3;
                            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getScrollBarSize() >> 8), 2637 - TextUtils.indexOf((CharSequence) "", '0'), 42 - (ViewConfiguration.getFadingEdgeLength() >> 16), -1974939032, false, $$e(b3, b4, b4), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                        }
                        jArr[i5] = ((Long) ((Method) objColorUtils2).invoke(null, objArr3)).longValue();
                        Object[] objArr4 = {artificialStackFrames, artificialStackFrames};
                        Object objColorUtils3 = ICustomTabsService.ColorUtils(1612511129);
                        if (objColorUtils3 == null) {
                            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ('0' - AndroidCharacter.getMirror('0')), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 5124, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 80, -1683002787, false, "d", new Class[]{Object.class, Object.class});
                        }
                        ((Method) objColorUtils3).invoke(null, objArr4);
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                } else {
                    int i6 = artificialStackFrames.IsEnabledMessage;
                    try {
                        Object[] objArr5 = {Integer.valueOf(IsEnabledMessageCompanion[i2 + i6])};
                        Object objColorUtils4 = ICustomTabsService.ColorUtils(749395485);
                        if (objColorUtils4 == null) {
                            char windowTouchSlop = (char) (46918 - (ViewConfiguration.getWindowTouchSlop() >> 8));
                            int i7 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1682;
                            int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 34;
                            byte b5 = (byte) ($$d & 1);
                            byte b6 = (byte) (b5 - 1);
                            objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(windowTouchSlop, i7, packedPositionChild, -686210087, false, $$e(b5, b6, b6), new Class[]{Integer.TYPE});
                        }
                        try {
                            Object[] objArr6 = {Long.valueOf(((Long) ((Method) objColorUtils4).invoke(null, objArr5)).longValue()), Long.valueOf(i6), Long.valueOf(FlutterError), Integer.valueOf(c)};
                            Object objColorUtils5 = ICustomTabsService.ColorUtils(1912295340);
                            if (objColorUtils5 == null) {
                                byte b7 = (byte) 0;
                                byte b8 = b7;
                                objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) View.MeasureSpec.getMode(0), KeyEvent.getDeadChar(0, 0) + 2638, 42 - TextUtils.getOffsetBefore("", 0), -1974939032, false, $$e(b7, b8, b8), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                            }
                            jArr[i6] = ((Long) ((Method) objColorUtils5).invoke(null, objArr6)).longValue();
                            try {
                                Object[] objArr7 = {artificialStackFrames, artificialStackFrames};
                                Object objColorUtils6 = ICustomTabsService.ColorUtils(1612511129);
                                if (objColorUtils6 == null) {
                                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getLongPressTimeout() >> 16), (ViewConfiguration.getTapTimeout() >> 16) + 5125, TextUtils.lastIndexOf("", '0', 0, 0) + 80, -1683002787, false, "d", new Class[]{Object.class, Object.class});
                                }
                                ((Method) objColorUtils6).invoke(null, objArr7);
                            } catch (Throwable th2) {
                                Throwable cause2 = th2.getCause();
                                if (cause2 == null) {
                                    throw th2;
                                }
                                throw cause2;
                            }
                        } catch (Throwable th3) {
                            Throwable cause3 = th3.getCause();
                            if (cause3 == null) {
                                throw th3;
                            }
                            throw cause3;
                        }
                    } catch (Throwable th4) {
                        Throwable cause4 = th4.getCause();
                        if (cause4 == null) {
                            throw th4;
                        }
                        throw cause4;
                    }
                }
            }
            char[] cArr = new char[i];
            artificialStackFrames.IsEnabledMessage = 0;
            while (artificialStackFrames.IsEnabledMessage < i) {
                int i8 = $10 + 115;
                $11 = i8 % 128;
                if (i8 % 2 == 0) {
                    cArr[artificialStackFrames.IsEnabledMessage] = (char) jArr[artificialStackFrames.IsEnabledMessage];
                    Object[] objArr8 = {artificialStackFrames, artificialStackFrames};
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1612511129);
                    if (objColorUtils7 == null) {
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion((char) Color.alpha(0), 5125 - TextUtils.getTrimmedLength(""), 79 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), -1683002787, false, "d", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils7).invoke(null, objArr8);
                    throw null;
                }
                cArr[artificialStackFrames.IsEnabledMessage] = (char) jArr[artificialStackFrames.IsEnabledMessage];
                Object[] objArr9 = {artificialStackFrames, artificialStackFrames};
                Object objColorUtils8 = ICustomTabsService.ColorUtils(1612511129);
                if (objColorUtils8 == null) {
                    objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1), 5126 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 78, -1683002787, false, "d", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils8).invoke(null, objArr9);
                int i9 = $10 + 115;
                $11 = i9 % 128;
                int i10 = i9 % 2;
            }
            objArr[0] = new String(cArr);
        }

        private Companion() {
        }

        public static StockTradingPushStatusColor FlutterError(int p0) {
            StockTradingPushStatusColor[] stockTradingPushStatusColorArrValues;
            int length;
            StockTradingPushStatusColor stockTradingPushStatusColor;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 29;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                stockTradingPushStatusColorArrValues = StockTradingPushStatusColor.values();
                length = stockTradingPushStatusColorArrValues.length;
            } else {
                stockTradingPushStatusColorArrValues = StockTradingPushStatusColor.values();
                length = stockTradingPushStatusColorArrValues.length;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    stockTradingPushStatusColor = null;
                    break;
                }
                int i4 = ColorUtilsCompanion + 9;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    stockTradingPushStatusColor = stockTradingPushStatusColorArrValues[i3];
                    if (StockTradingPushStatusColor.access$getId$p(stockTradingPushStatusColor) == p0) {
                        break;
                    }
                    i3++;
                } else {
                    stockTradingPushStatusColor = stockTradingPushStatusColorArrValues[i3];
                    int i5 = 11 / 0;
                    if (StockTradingPushStatusColor.access$getId$p(stockTradingPushStatusColor) == p0) {
                        break;
                    }
                    i3++;
                }
            }
            return stockTradingPushStatusColor == null ? StockTradingPushStatusColor.DEFAULT : stockTradingPushStatusColor;
        }

        static {
            char[] cArr = new char[2156];
            ByteBuffer.wrap("f\u0081¡ÏèÁ3×z\u0095\u0085ÐÌß\u0017á^â\u0099å õëê2ú}°\u0084\u0089Ï\u0081\u0016\u009aQ\u0089\u0098\u0091£\u0082ê¹5\u0098|³\u0087\u00adÎ·\t°PIJZ\u008d\u0014Ä\u001a\u001f\fVN©\u000bà\u0004;:r9µ>\u008c.Ç1\u001e!Qk¨CãW:U}E´p\u008fNÆa\u0019nPx«râi3\u0001ôO½AfW/\u0015ÐP\u0099_Ba\u000bbÌeõu¾jgz(0Ñ\u001b\u009a\u001cC\u0010\u0004\u0018\u0090qW(\u001e-Å\"\u008ces*:/á\u0019¨\u0003o\u001fV\t\u001dFÄ\u0005\u008bprt9qàh§bnwUi\u001ceÃU\u008aQqY8RÿF¦®m 3\u0001ôN½PfB/\u0015ÐS\u0099WB#\u000bvÌqõs¾i\u0081,Fc\u000f}Ôo\u009d8bi+tðM¹\u0005~^GC\f[ÕO\"ýå¤¬¼w¾>§Á¹\u0088¨SÞ\u001a¨Ý¹ä\u00ad¯\u008av\u00989öÀÐ\u008bøRö\u0015æ3\u0001ôO½EfU/[Ð\u0018\u0099\u001eBn\u000bvÌvõu¾wgt(\u00003\\ôD½\nfC/UÐX\u0099DB#\u000btÌfõx¾kg}(\u0006Ñ\f\u009a:C\u0010\u0004\u001eÍ\u0000ö.¿.`))3Òl\u0014×ÓÏ\u009a\u0081AÈ\bÞ÷Ó¾Ïe¨,ÿëíÒó\u0099à@ö\u000f\u008dö\u0087½±d\u009b#\u0095ê\u008bÑ¥\u0098¥G¢\u000e¸õäÎh\t1@4\u009b;Ò'-;d4¿Kö\u00031\u0003\b\u0017C_\u009a\u0017Õo,cgb¾uù<0n\u000bw3LôB½CfO/UÐO3\u0001ôX½]fR/NÐR\u0099]B\"\u000bdÌjõr¾6g|(\nÑ\u0005\u009a\u0010C(\u00046ÍYö\u001f¿/`*)5Òp\u009b5\\<\u0005ÂÎÝ÷Ð¸ÐaÔì°+ébì¹ãðÿ\u000fãFì\u009d\u0093ÔÕ\u0013Û*Ãa\u0087¸Í÷»\u000e´E¡\u009c\u0099Û\u0087\u0012è)°`\u0089¿\u0099ö\u00813\u0001ôX½]fR/NÐR\u0099]B\"\u000bjÌjõ~¾6g~(\u0006Ñ\n\u009a\u000bC\u001b\u0004\u0016Í\u0001ö'¿\u0007`7)2Ò2\u009b&\\}\u0005ßÎÆ_\u009a\u0098ÔÑÚ\nÌC\u008e¼ÂõÎ.ûgè ÿ\u0099òÒç\u000búD\u0080[\u0087\u009c\u009fÕÑ\u000e\u0098G\u0094¸\u0085ñ\u0087*²có¤°\u009d¨Ö±\u000f½3@ôN½EfR/_Ð\u0019\u0099^Bh\u000br;\u0099üÃµÎnÖ'ÁØ\u0080\u0091ÎJü\u0003òÄþý÷¶øoù \u0083Ù\u0095\u0092\u0090K\u0095÷E0KyL¢QëL\u0014T³btz3\\ôD½\nfQ/HÐX\u0099TBx\u000beÌwõ2¾tgs(\u0001Ñ\u001d\u009a\u0003C\u001f\u0004\u0018Í\u0000ö\u0004¿8`\")23IôN½JfXNÛ\u0089ËÀÓ\u001b×RÖ\u00adÁäÁ?¦vð±ÿ\u0088êÃ²\u001aõU\u008e¬Ãç\u0084>\u009ey\u009c°\u0084\u008b\u0093Âá\u001d¥Tµ¯\u00adæý!°xH³G\u008aBÅe\u001cZW@®~éQ s{a²q\u008dvÄp\u001f\u001aV\u0006\u0091\u00143^ôN½VfR/SÐD\u0099DB#\u000buÌzõo¾7gp(\u000bÑF\u009a\u0001C\u001b\u0004\u0019Í\u0001ö\u0016¿d` )0Ò(\u009bx\\5\u0005ÍÎÂ÷Ç¸àaß*ÅÓû\u0094Ô]ò\u0006äÏôðó¹ÿb\u009f3^ôN½VfR/SÐD\u0099DB#\u000buÌzõo¾7gp(\u000bÑF\u009a\u0001C\u001b\u0004\u0019Í\u0001ö\u0016¿d`5)/Òs\u009b5\\\"\u0005Å3^ôN½VfR/SÐD\u0099DB#\u000buÌzõo¾7gp(\u000bÑF\u009a\u0001C\u001b\u0004\u0019Í\u0001ö\u0016¿d`5)/Òs\u009b:\\2\u0005Ï3^ôN½VfR/SÐD\u0099DB#\u000buÌzõo¾7gp(\u000bÑF\u009a\u0001C\u001b\u0004\u0019Í\u0001ö\u0016¿d`5)/Òs\u009b;\\0\u0005Ï3^ôN½VfR/SÐD\u0099DB#\u000buÌzõo¾7gp(\u000bÑF\u009a\u0001C\u001b\u0004\u0019Í\u0001ö\u0016¿d`5)/Òs\u009b;\\=\u0005Ï ÀçÑ®ÓuÁ<ÑÃÉlk«1â<9$p3\u008frÆ7\u001d\bT\b\u0093\u001cª\u001aá\u00168\u000b-¨ê¹£»x©1\u00adÎ²\u0087¥\\\u008e\u0015\u0082\u0013,Ôu\u009dpF\u007f\u000fcð\u007f¹pb\u000f+Mì\\ÕP\u009eYGZ\b5ñ*º:c8$yí.Ö5\u009f\t@\u000e\t\u0002ò\u0007»\b|S%òîý×ü\u0098æAð\nõóü´Õ}Ì&ÞïÁÐß\u0099ÏBî\u000b¡Ì¯µ£\u0017ÿÐ£\u0099¿B±\u000b ô¦½¼fÜ/\u0094è\u0094Ñ\u0080\u009aÑCØ\f¾õþ¾ìg¯ äéÿÒë\u009bÝDÖ\r\u0090öÓ¿ÚxÄ!?ê6Ó.\u009c8Eh\u000e<÷\u0019°\u001by\u001e\"\u0010ë\u0013Ô\u001a\u009d@F`\u000fw5Ëò\u0097»\u008b`\u0085)\u0094Ö\u0092\u009f\u0088Dè\r Ê ó´¸åaì.\u008a×Ê\u009cØE\u009b\u0002ÙËÉðØ¹ïfà/úÔø\u009dïZü\u0003\u0014ÈMñ\u001f¾\u001cg\u001c,\u001bÕ+\u00926[=\u0000eÉ#ö2\u0003\u0098ÄÁ\u008dÄVË\u001f×àË©Är»;óüóÅç\u008e¶W¿\u0018Ùá\u0092ª\u0090s\u00884\u0097ý\u0089Æ·\u008f²P·\u0019½â¨«\u0090l£5[þDÇ^\u0088TQG\u001aMãt¤wm06{ÿsÀ~\u0089'R\u0007\u001b\u00103\u0001ôN½PfB/\u0015Ð^\u0099^Bd\u000brÌ,õu¾wg{(\u001bÑF\u009a\u0006C\u0012\u0004\u0014Í\u0001ö\u0015¿9`\")2Ò+\u009b?\\0\u0005ÉÎ\u0087÷Ð¸Ü\u0019\u000fÞ(\u0097,L>\u00051ú>³\"h\u0002!\u000fæ\u000bC\u0007\u0084\u0019Í\u0013\u0016\u0013_\t \u001cé\u00023MôC½VfN/WÐ^\u0099EB`×î\u0010öY¸\u0082ãËú4ê}æ¦Êï×(Å\u0011\u0080ZÏ\u0083ÅÌ«5³~´§©3XôI½KfY/\u0002Ð\u0001\u0099@Ã©\u0004®Mª\u0096¤ß¨ ¾i³ûI<NuJ®DçH\u0018^QS\u008aRÃ~\u0004;=*õs2t{p ~ér\u0016d_i\u0084hÍD\n\u00013\u0010x|¡\u001eîa3\\ôD½\nfQ/HÐX\u0099TBx\u000beÌwõ2¾tg}(\u000bÑ\r\u009a\t3]ôO½O\u0083ùDô\rãÖÿ\u009fé`ñ)íòÍ\u0006\u0002Á6\u00889Sl\u001a\u0005å/¬3w\u0014>\u0002ù\u0003À\u0014\u008bTR\u0019\u001dmäw¯(vP1~økÃs\u008aJUOØ6\u001f\u001cV\u0019\u008d\nÄ\f;\u0007r\r©tà\f'\u001e\u001e\u000eU`\u008c)ÃC:XqP¨Sï\u0002&K\u001dGTa\u008b>Âa9<p9\u0082GEm\fh×{\u009e}av(|ó\u0005º}}oD\u007f\u000f\u0011ÖX\u00992`)+!ò\"µs|:G6\u000e\u0010ÑO\u0098\u0010cM*Hí$´²\u007fµ\u008f2H*\u0001dÚ'\u00935l+%:þ\u0014·\tp\u001fI\u00173IôD½HfE/\\Ð^\u0099CBe\u000e¬É½\u0080¿[\u00ad\u0012öíõÿÉ8ßqßª×ãÇ\u001c×3\\ôD½\nfQ/HÐX\u0099TBx\u000beÌwõ2¾{g`(\u000eÑ\u0006\u009a\u00013\\ôD½\nfJ/_ÐE\u0099^Bh\u000bjÌ-õm¾|g\u007f(\u001a3\u001f3\\ôD½\nfR/_ÐT\u0099EB\u007f\u000bc3\u001e3\\ôD½\nfC/OÐ^\u0099\\Bi\u000b(Ìsõn¾vgv(\u001aÑ\u000b\u009a\u0011áf&pof´cýK\u0002aK&\u0090\u0015\u001eÎÙÖ\u0090\u0098KÑ\u0002ÝýÌ´Îoû&ºá÷Øç\u0093åJç\u0005\u0098ü\u0088·\u0087n\u009e)\u0080à\u0088Û\u0097q;¶<ÿ8$6m:\u0092,Û!\u0000PI\u0007\u008e\u0015·\u0005üD%\u0007jx\u0093tØr\u0001~F`\u008fe3IôN½JfD/HÐ^\u0099SBR\u000b~Ì;õ*¾6ga(\u000bÑ\u0003\u009a:C\u0006\u0004CÍBö^¿-`\").Ò8\u009b$\\:\u0005ÏÎö÷Ú¸\u0087a\u008eNÒ\u0089ÕÀÑ\u001bßRÓ\u00adÅäÈ?¹vú±÷\u0088èÃå\u001aåU\u0091¬¬ç\u008d>\u0081y\u008b°À\u008b\u008dÂ´\u001d²T¾¯´æ¤!«\u0000\u001eÇ\u0019\u008e\u001dU\u0013\u001c\u001fã\tª\u0004qu8'ÿ6Æ$\u008d6T}\u001b\u000eâO©\u001dp_7NþLÅ^\u008c%S&\u001agå·\"ºkµ°¸ù¨\u0006¬Oá\u0094\u0080Ý\u009c\u001a\u0096#½h\u0080±\u009cþù\u0007ùLõ\u0095åÒÚ\u001bò ·i\u0082¶\u0096ÿÙ\u0004ÆMÆ\u008aÈÓ \u0018>!?n\u001e·>üs\u0005F3\\ôD½\nfC/UÐX\u0099DBa\u000biÌbõx¾|g`3\\ôD½\nfC/UÐX\u0099DBd\u000bkÌbõ{¾|g<(\rÑ\u001d\u009a\fC\u0012\u0004\u001fÍZö\u0017¿#`))'Ò8\u009b$\\#\u0005ÞÎÀ÷Ì¸ËHÍ\u008fçÆâ\u001dñT÷«üâö9\u0082pÜ·\u0099\u008e\u0088Uo\u0092wÛ9\u0000pI|¶mÿo$Zm\u001bªT\u0093FØY\u0001QN0·:ü/%cb!«#3ZôN½WfU/\u0017À\u008a\u0007\u0088N\u0080\u0095\u0098ÜÙ#\u0089j\u008b±£øå?¿\u0006´M¹\u0094ªÛ\u008f\"ÕiÚ°Ü÷Æ>Ê3_ôN½IfT/\u0014Ð_\u0099GB#\u000bkÌbõu¾wgy(\nÑ\u0011\u009a\u00163_ôN½IfT/\u0014ÐD\u0099VB#\u000b`Ìbõw¾|gM(\fÑ\t\u009a\bC\u001b\u0004\tÍ\u0015¼j{{2|éa !_q\u0016cÍ\u0016\u0084_CUzM1sèC§?^3\u0015#Ì\"\u008b:B83\\ôD½\nfJ/_ÐE\u0099^Bh\u000bjÌ-õ}¾wgv(\u001dÑ\u0007\u009a\fC\u001a\u0004UÍ\u0005ö\u0014¿'`2)$3\\ôD½\nfC/UÐX\u0099DB#\u000bwÌfõq¾lg<(\u000eÑ\u001e\u009a\u0001C!\u0004\u0015Í\u0015ö\u001c¿/3\\ôD½\nfN/^ÐZ\u0099\u001eBo\u000bsÌjõp¾}g<(\tÑ\u0001\u009a\u000bC\u0019\u0004\u001eÍ\u0006ö\u0001¿8`.).Ò)3\\ôD½\nfQ/HÐX\u0099TBx\u000beÌwõ2¾{gg(\u0006Ñ\u0004\u009a\u0001CP\u0004\u001dÍ\u001dö\u001f¿-`\")2Ò-\u009b$\\:\u0005ÂÎÝ\u0002TÅL\u008c\u0002WZ\u001eKáL¨Ls`:cý%Äv\u008fdVs\u0019\u000bà\u0004«Cr\u00105\u001aü\u0012Ç\u001e\u008e'Q=\u00188ã'ª7m54Ð3\\ôD½\nfR/CÐD\u0099DBh\u000bkÌ\\õy¾agf(AÑ\n\u009a\u0010C\u0017\u0004\u0017Í\u0010ö_¿,`.).Ò:\u009b3\\!\u0005ÜÎÛ÷Ë¸ÑaÌ¨\u008bo\u0093&Ýý\u0080´\u0088K\u008e\u0002\u0083Ùµ\u0090£Wún©%»ü¬³ÔJÛ\u0001\u009cØÏ\u009fÅVÍmÁ$øûâ²çIø\u0000èÇê\u009e\u000f3\\ôD½\nfW/_ÐY\u0099TBb\u000btÌ\\õx¾ugy(\u0002ÑF\u009a\u0007C\u000b\u0004\u0012Í\u0018ö\u0015¿d`!))Ò3\u009b1\\6\u0005ÞÎÙ÷Ð¸ÖaÖ*Áé¦ \u0019g\u00103\u0014õû3\u0001ôO½AfW/\u0015ÐF\u0099UB`\u000bsÌ\\õl¾pgb(\n ¿çñ®ÿué<«Ãú\u008aáQÐ\u0018ÓßØæÖ\u00ad\u0088tÎ;°Â¥\u0089¾P¢\u0017¤Þ¤å«¬«s\u009e:\u009bÁ\u008d\u0088\u0091O\u0089d\u0082£ÌêÂ1Ôx\u0096\u0087ÇÎÜ\u0015í\\î\u009bå¢ëéµ0ö\u007f\u0089\u0086\u0085Í\u009f\u0014\u0099B\u0097\u0085ÙÌ×\u0017Á^\u0083¡ÒèÉ3øzû½ð\u0084þÏ \u0016õY\u009c \u0093ë\u00862\u008c3\u0001ôX½]fR/\u0015ÐF\u0099UB`\u000bsÌ\\õh¾kgs(\fÑ\rÒC\u0015\u001a\\\u001f\u0087\u0010Î\f1\u0010x\u001f£`ê(-(\u0014<_t\u0086<ÉD0H{D¢cåT,W\u0017_^d\u0081jÈa3@zp½tä\u008c/\u009e\u0016\u0087Y¢\u0080\u008bË\u00922¡u¼¼èç°.·³®tà=îæø¯ºPú\u0019ìÂÖ\u008böLËuÃ>Å3\u0001ôO½AfW/\u0015ÐU\u0099CBy\u000bYÌwõu¾tgw3\u0001ôO½AfW/\u0015ÐD\u0099_Bn\u000bmÌfõh¾6gp(\u001cÑ\u001c\u009a\u0003C\u0011\u0004\u0017Í\u0010ö\u0014¿8`#3\u0001ôX½]fR/NÐR\u0099]B\"\u000bjÌjõ~¾6g~(\u0006Ñ\n\u009a\u0007C\r\u0004\u000fÍ\u0012ö\u001e¿&`#)%Ò/\u009b\t\\9\u0005ÂÎÀ÷\u008c¸Ìa×k=¬så}>kw)\u0088iÁ\u007f\u001aES[\u0094\\\u00adCæ@3\u0001ôO½AfW/\u0015ÐU\u0099CBy\u000baÌzõn¾v3\u0001ôO½AfW/\u0015ÐU\u0099CBy\u000bkÌfõ{¾w3\u0001ôO½AfW/\u0015ÐU\u0099CBy\u000biÌqõu¾|þ\\9\u0012p\u001c«\nâH\u001d\bT\u001e\u008f$Æ-\u0001382s#3\u0001ôO½AfW/\u0015ÐU\u0099CBy\u000bvÌdõ}¾pgb(\f#\u0085äË\u00adÅvÓ?\u0091ÀÑ\u0089ÇRý\u001bÝÜîåõ®ø3\u0001ôO½EfU/[Ð\u0018\u0099TBb\u000bqÌmõp¾vgs(\u000bÑ\u001b\u009aJCP\u0004\u0003Í\u0016ö^¿(`4)4Ò6\u0080ÏG\u0088\u000e\u0084Õ\u009b\u009cÛc\u008e*\u0097ñ\u00ad¸¬\u007f¢F¥\r¤Ôó\u009bãbÕ)ßðã·Ý~ÛEÍ\fáÓí\u009aÈaü(ôïù¶\u0007}\u0015]õ\u009a¯Ó¢\bºA\u00ad¾ì÷\u00ad,\u0096e\u0082¢\u0098\u009b\u009aÐ\u0099\t\u00953\u001eôM½Bf\u0001/\u00003\u0001ô[½VfN/YÐ\u0018\u0099CBh\u000bjÌeõ3¾tgs(\u001fÑ\u001bø\u0016?\u0006v\u001a\u00ad\u0012ä\t\u001b\u0007R\f\u0089|À>\u00073>/u\"¬+ãY\u001aDQR\u0088\u000fÏW\u0006D\u0090ÿWÿ\u001eûÅÛ\u008cËsÏ:Þáï¨ÙoÍVÕ\u001d\u008aÄÜ\u008b½3\u0001ôN½PfB/\u0015ÐZ\u0099UBi\u000boÌbõC¾zg}(\u000bÑ\r\u009a\u0006C\r\u0004UÍ\fö\u001c¿&3LôG½QfD/IÐC\u0099QBn\u000bmÌpÂK\u0005\u0004L\u001a\u0097\bÞ_!\u0010h\u0015³2ú\"==\u0004%3\u0001ôO½EfU/[Ð\u0018\u0099TBb\u000bqÌmõp¾vgs(\u000bÑ\u001b\u009aJCP\u0004\u001fÍ\u0004ö^¿+`7)0Ò.\u009bx\\+\u0005ÁÎÅ(\u001aï@¦M}U4BË\u0003\u0082HYf\u0010h×qîi¥d|f<Âûï²ãiî ÷ßõ\u0096èMÎ3\u0001ôO½EfU/[Ð\u0018\u0099]Bd\u000buÌ`õ3¾ig`(\u0000Ñ\u000e\u009a\fC\u0012\u0004\u001eÍ\u0007ö^¿)`2)2Òr\u009bf\\|\u0005ÏÎÆ÷Ï¸\u0091aÕ*ÜÓí\u0094ù]ë\u0006÷Ïóðå¹äbÃ+\u008bì\u0086\u0095\u0091^\u008c\u0007\u009bÈ¢ñ\u00ad".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 2156);
            IsEnabledMessageCompanion = cArr;
            FlutterError = -4860042479805729749L;
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1638)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:310)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] ColorUtils(android.content.Context r62, int r63, int r64, int r65) {
            /*
                Method dump skipped, instruction units count: 14112
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.order.presentation.model.mapper.StockTradingPushStatusColor.Companion.ColorUtils(android.content.Context, int, int, int):java.lang.Object[]");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private StockTradingPushStatusColor(String str, int i, int i2) {
        this.id = i2;
    }

    public static final /* synthetic */ int access$getId$p(StockTradingPushStatusColor stockTradingPushStatusColor) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 21;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = stockTradingPushStatusColor.id;
        int i6 = i2 + 19;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    static {
        StockTradingPushStatusColor[] stockTradingPushStatusColorArr$values = $values();
        $VALUES = stockTradingPushStatusColorArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(stockTradingPushStatusColorArr$values);
        INSTANCE = new Companion(null);
        int i = ColorUtils + 59;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public final int getColor() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (WhenMappings.$EnumSwitchMapping$0[ordinal()] == 1) {
            int i4 = ColorUtilsCompanion + 9;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return R.color.IsEnabledMessage;
        }
        return R.color.ColorUtilsCompanion;
    }

    public static StockTradingPushStatusColor valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        StockTradingPushStatusColor stockTradingPushStatusColor = (StockTradingPushStatusColor) Enum.valueOf(StockTradingPushStatusColor.class, str);
        int i3 = FlutterError + 13;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 41 / 0;
        }
        return stockTradingPushStatusColor;
    }

    public static StockTradingPushStatusColor[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockTradingPushStatusColor[] stockTradingPushStatusColorArr = (StockTradingPushStatusColor[]) $VALUES.clone();
        int i4 = FlutterError + 65;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingPushStatusColorArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[StockTradingPushStatusColor.values().length];
            try {
                iArr[StockTradingPushStatusColor.CANCELED.ordinal()] = 1;
                int i = FlutterError + 55;
                IsEnabledMessage = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i3 = FlutterError + 49;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    public static EnumEntries<StockTradingPushStatusColor> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return $ENTRIES;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ StockTradingPushStatusColor[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockTradingPushStatusColor[] stockTradingPushStatusColorArr = {DEFAULT, ALTERED, APPROVED, CANCELED, CREATED, ENABLED, ENTRY_CANCELED, ENTRY_COMPLETED, ENTRY_EXPIRED, ENTRY_LONG, ENTRY_PARTIAL, ENTRY_REJECTED, ENTRY_SENT, ENTRY_SHORT, ENTRY_UNPAIRED, ENTRY_WAITING, EXECUTED, EXIT_ALTERED, EXIT_CANCELED, EXIT_DISMOUNT_COMPLETE, EXIT_DISMOUNT_LONG, EXIT_DISMOUNT_REJECTED, EXIT_DISMOUNT_SENT, EXIT_DISMOUNT_SHORT, EXIT_DISMOUNT_UNPAIRED, EXIT_GAIN, EXIT_GAIN_COMPLETE, EXIT_GAIN_LONG, EXIT_GAIN_PARTIAL, EXIT_GAIN_REJECTED, EXIT_GAIN_SENT, EXIT_GAIN_SHORT, EXIT_GAIN_UNPAIRED, EXIT_LOSS, EXIT_LOSS_COMPLETE, EXIT_LOSS_LONG, EXIT_LOSS_PARTIAL, EXIT_LOSS_REJECTED, EXIT_LOSS_SENT, EXIT_LOSS_SHORT, EXIT_LOSS_UNPAIRED, EXIT_WAITING, EXPIRED, FINISHED, FIRST_EXIT_WAITING, GAIN_PARCIAL, GAIN_REJECTED, GAIN_SENT, LOSS_PARTIAL, LOSS_REJECTED, LOSS_SENT, OK, PANIC, PARTIAL_EXECUTED, PARTIAL_GAIN_PARTIAL, PARTIAL_GAIN_REJECTED, PARTIAL_GAIN_SENT, REJECTED, SECOND_EXIT_WAITING, SENT, STARTED, VALIDATE_SUITABILITY, VOIDED, WAITING, WAITING_CONFIRMATION};
        int i4 = ColorUtilsCompanion + 101;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 0 / 0;
        }
        return stockTradingPushStatusColorArr;
    }
}
