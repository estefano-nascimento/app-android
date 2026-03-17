package androidx.paging;

import androidx.recyclerview.widget.ListUpdateCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\r\u001a\u00020\f\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/paging/OverlappingListsDiffDispatcher;", "", "<init>", "()V", "T", "Landroidx/paging/NullPaddedList;", "p0", "p1", "Landroidx/recyclerview/widget/ListUpdateCallback;", "p2", "Landroidx/paging/NullPaddedDiffResult;", "p3", "", "FlutterError", "(Landroidx/paging/NullPaddedList;Landroidx/paging/NullPaddedList;Landroidx/recyclerview/widget/ListUpdateCallback;Landroidx/paging/NullPaddedDiffResult;)V", "PlaceholderUsingUpdateCallback"}, k = 1, mv = {1, 4, 2})
public final class OverlappingListsDiffDispatcher {
    public static final OverlappingListsDiffDispatcher INSTANCE = new OverlappingListsDiffDispatcher();

    private OverlappingListsDiffDispatcher() {
    }

    public static <T> void FlutterError(NullPaddedList<T> p0, NullPaddedList<T> p1, ListUpdateCallback p2, NullPaddedDiffResult p3) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        PlaceholderUsingUpdateCallback placeholderUsingUpdateCallback = new PlaceholderUsingUpdateCallback(p0, p1, p2);
        p3.getFlutterError().IsEnabledMessage(placeholderUsingUpdateCallback);
        int iMin = Math.min(placeholderUsingUpdateCallback.IsEnabledMessage.getMessages_gKt(), placeholderUsingUpdateCallback.ToggleMessageCompanion);
        int messages_gKt = placeholderUsingUpdateCallback.ColorUtilsCompanion.getMessages_gKt() - placeholderUsingUpdateCallback.ToggleMessageCompanion;
        if (messages_gKt > 0) {
            if (iMin > 0) {
                placeholderUsingUpdateCallback.ColorUtils.IsEnabledMessage(0, iMin, DiffingChangePayload.PLACEHOLDER_POSITION_CHANGE);
            }
            placeholderUsingUpdateCallback.ColorUtils.FlutterError(0, messages_gKt);
        } else if (messages_gKt < 0) {
            placeholderUsingUpdateCallback.ColorUtils.ColorUtilsCompanion(0, -messages_gKt);
            int i = iMin + messages_gKt;
            if (i > 0) {
                placeholderUsingUpdateCallback.ColorUtils.IsEnabledMessage(0, i, DiffingChangePayload.PLACEHOLDER_POSITION_CHANGE);
            }
        }
        placeholderUsingUpdateCallback.ToggleMessageCompanion = placeholderUsingUpdateCallback.ColorUtilsCompanion.getMessages_gKt();
        int iMin2 = Math.min(placeholderUsingUpdateCallback.IsEnabledMessage.getColorUtilsCompanion(), placeholderUsingUpdateCallback.IsEnabledMessageCompanion);
        int colorUtilsCompanion = placeholderUsingUpdateCallback.ColorUtilsCompanion.getColorUtilsCompanion();
        int i2 = placeholderUsingUpdateCallback.IsEnabledMessageCompanion;
        int i3 = colorUtilsCompanion - i2;
        int i4 = placeholderUsingUpdateCallback.ToggleMessageCompanion + placeholderUsingUpdateCallback.ToggleMessage + i2;
        int i5 = i4 - iMin2;
        boolean z = i5 != placeholderUsingUpdateCallback.IsEnabledMessage.IsEnabledMessageCompanion() - iMin2;
        if (i3 > 0) {
            placeholderUsingUpdateCallback.ColorUtils.FlutterError(i4, i3);
        } else if (i3 < 0) {
            placeholderUsingUpdateCallback.ColorUtils.ColorUtilsCompanion(i4 + i3, -i3);
            iMin2 += i3;
        }
        if (iMin2 > 0 && z) {
            placeholderUsingUpdateCallback.ColorUtils.IsEnabledMessage(i5, iMin2, DiffingChangePayload.PLACEHOLDER_POSITION_CHANGE);
        }
        placeholderUsingUpdateCallback.IsEnabledMessageCompanion = placeholderUsingUpdateCallback.ColorUtilsCompanion.getColorUtilsCompanion();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0002\u0018\u0000 \u001a*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u001aB+\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0016\u0010\u0010\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0016\u0010\u000e\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015"}, d2 = {"Landroidx/paging/OverlappingListsDiffDispatcher$PlaceholderUsingUpdateCallback;", "T", "Landroidx/recyclerview/widget/ListUpdateCallback;", "Landroidx/paging/NullPaddedList;", "p0", "p1", "p2", "<init>", "(Landroidx/paging/NullPaddedList;Landroidx/paging/NullPaddedList;Landroidx/recyclerview/widget/ListUpdateCallback;)V", "", "", "", "IsEnabledMessage", "(IILjava/lang/Object;)V", "FlutterError", "(II)V", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Landroidx/recyclerview/widget/ListUpdateCallback;", "ColorUtils", "Landroidx/paging/NullPaddedList;", "I", "WakelockPlusApi", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "ToggleMessage", "Companion"}, k = 1, mv = {1, 4, 2})
    static final class PlaceholderUsingUpdateCallback<T> implements ListUpdateCallback {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        final ListUpdateCallback ColorUtils;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        final NullPaddedList<T> IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        final NullPaddedList<T> ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        int ToggleMessageCompanion;
        int ToggleMessage;

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        private int FlutterError;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        private int WakelockPlusApi;

        public PlaceholderUsingUpdateCallback(NullPaddedList<T> nullPaddedList, NullPaddedList<T> nullPaddedList2, ListUpdateCallback listUpdateCallback) {
            Intrinsics.checkNotNullParameter(nullPaddedList, "");
            Intrinsics.checkNotNullParameter(nullPaddedList2, "");
            Intrinsics.checkNotNullParameter(listUpdateCallback, "");
            this.IsEnabledMessage = nullPaddedList;
            this.ColorUtilsCompanion = nullPaddedList2;
            this.ColorUtils = listUpdateCallback;
            this.ToggleMessageCompanion = nullPaddedList.getMessages_gKt();
            this.IsEnabledMessageCompanion = nullPaddedList.getColorUtilsCompanion();
            this.ToggleMessage = nullPaddedList.getToggleMessageCompanion();
            this.WakelockPlusApi = 1;
            this.FlutterError = 1;
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public final void FlutterError(int p0, int p1) {
            if (p0 < this.ToggleMessage || this.FlutterError == 2) {
                if (p0 > 0 || this.WakelockPlusApi == 2) {
                    this.ColorUtils.FlutterError(p0 + this.ToggleMessageCompanion, p1);
                } else {
                    int iMin = Math.min(p1, this.ToggleMessageCompanion);
                    if (iMin > 0) {
                        this.WakelockPlusApi = 3;
                        this.ColorUtils.IsEnabledMessage((0 - iMin) + this.ToggleMessageCompanion, iMin, DiffingChangePayload.PLACEHOLDER_TO_ITEM);
                        this.ToggleMessageCompanion -= iMin;
                    }
                    int i = p1 - iMin;
                    if (i > 0) {
                        this.ColorUtils.FlutterError(this.ToggleMessageCompanion, i);
                    }
                }
            } else {
                int iMin2 = Math.min(p1, this.IsEnabledMessageCompanion);
                if (iMin2 > 0) {
                    this.FlutterError = 3;
                    this.ColorUtils.IsEnabledMessage(this.ToggleMessageCompanion + p0, iMin2, DiffingChangePayload.PLACEHOLDER_TO_ITEM);
                    this.IsEnabledMessageCompanion -= iMin2;
                }
                int i2 = p1 - iMin2;
                if (i2 > 0) {
                    this.ColorUtils.FlutterError(p0 + iMin2 + this.ToggleMessageCompanion, i2);
                }
            }
            this.ToggleMessage += p1;
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public final void ColorUtilsCompanion(int p0, int p1) {
            if (p0 + p1 < this.ToggleMessage || this.FlutterError == 3) {
                if (p0 > 0 || this.WakelockPlusApi == 3) {
                    this.ColorUtils.ColorUtilsCompanion(p0 + this.ToggleMessageCompanion, p1);
                } else {
                    int iCoerceAtLeast = RangesKt.coerceAtLeast(Math.min(this.ColorUtilsCompanion.getMessages_gKt() - this.ToggleMessageCompanion, p1), 0);
                    int i = p1 - iCoerceAtLeast;
                    if (i > 0) {
                        this.ColorUtils.ColorUtilsCompanion(this.ToggleMessageCompanion, i);
                    }
                    if (iCoerceAtLeast > 0) {
                        this.WakelockPlusApi = 2;
                        this.ColorUtils.IsEnabledMessage(this.ToggleMessageCompanion, iCoerceAtLeast, DiffingChangePayload.ITEM_TO_PLACEHOLDER);
                        this.ToggleMessageCompanion += iCoerceAtLeast;
                    }
                }
            } else {
                int iCoerceAtLeast2 = RangesKt.coerceAtLeast(Math.min(this.ColorUtilsCompanion.getColorUtilsCompanion() - this.IsEnabledMessageCompanion, p1), 0);
                int i2 = p1 - iCoerceAtLeast2;
                if (iCoerceAtLeast2 > 0) {
                    this.FlutterError = 2;
                    this.ColorUtils.IsEnabledMessage(this.ToggleMessageCompanion + p0, iCoerceAtLeast2, DiffingChangePayload.ITEM_TO_PLACEHOLDER);
                    this.IsEnabledMessageCompanion += iCoerceAtLeast2;
                }
                if (i2 > 0) {
                    this.ColorUtils.ColorUtilsCompanion(p0 + iCoerceAtLeast2 + this.ToggleMessageCompanion, i2);
                }
            }
            this.ToggleMessage -= p1;
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public final void IsEnabledMessage(int p0, int p1, Object p2) {
            this.ColorUtils.IsEnabledMessage(p0 + this.ToggleMessageCompanion, p1, p2);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public final void IsEnabledMessageCompanion(int p0, int p1) {
            ListUpdateCallback listUpdateCallback = this.ColorUtils;
            int i = this.ToggleMessageCompanion;
            listUpdateCallback.IsEnabledMessageCompanion(p0 + i, p1 + i);
        }
    }
}
