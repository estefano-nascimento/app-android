package br.com.xpinc.acquisition.base.domain.mapper.input_actions;

import br.com.xpinc.acquisition.base.model.inputvalue.AcquisitionActionsOptionsResponse;
import br.com.xpinc.acquisition.commons.mapper.IListMapper;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputActionsOptionsVO;
import com.xpinc.soma.buttons.model.Action;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \r2\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\nH\u0002¢\u0006\u0004\b\b\u0010\f"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/input_actions/AcquisitionInputActionsMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IListMapper;", "Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionActionsOptionsResponse;", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputActionsOptionsVO;", "<init>", "()V", "", "p0", "FlutterError", "(Ljava/util/List;)Ljava/util/List;", "", "Lcom/xpinc/soma/buttons/model/Action$Operation;", "(Ljava/lang/String;)Lcom/xpinc/soma/buttons/model/Action$Operation;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionInputActionsMapper implements IListMapper<AcquisitionActionsOptionsResponse, AcquisitionInputActionsOptionsVO> {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Inject
    public AcquisitionInputActionsMapper() {
    }

    private static Action.Operation FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            if (!Intrinsics.areEqual(p0, "minus")) {
                if (Intrinsics.areEqual(p0, "plus")) {
                    int i3 = IsEnabledMessageCompanion + 91;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    return Action.Operation.PLUS;
                }
                return Action.Operation.UNKNOWN;
            }
            Action.Operation operation = Action.Operation.MINUS;
            int i5 = IsEnabledMessage + 71;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return operation;
        }
        Intrinsics.areEqual(p0, "minus");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/input_actions/AcquisitionInputActionsMapper$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IListMapper
    public final List<AcquisitionInputActionsOptionsVO> FlutterError(List<? extends AcquisitionActionsOptionsResponse> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        List<? extends AcquisitionActionsOptionsResponse> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        while (!(!it.hasNext())) {
            AcquisitionActionsOptionsResponse acquisitionActionsOptionsResponse = (AcquisitionActionsOptionsResponse) it.next();
            String title = acquisitionActionsOptionsResponse != null ? acquisitionActionsOptionsResponse.getTitle() : null;
            if (title == null) {
                int i4 = IsEnabledMessage;
                int i5 = i4 + 79;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                int i7 = i4 + 3;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                title = "";
            }
            String value = acquisitionActionsOptionsResponse != null ? acquisitionActionsOptionsResponse.getValue() : null;
            if (value == null) {
                int i9 = IsEnabledMessage + 19;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    int i10 = 43 / 0;
                }
                value = "";
            }
            String action = acquisitionActionsOptionsResponse != null ? acquisitionActionsOptionsResponse.getAction() : null;
            if (action == null) {
                action = "";
            }
            arrayList.add(new AcquisitionInputActionsOptionsVO(title, value, FlutterError(action)));
        }
        return arrayList;
    }

    static {
        int i = ColorUtils + 65;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            int i2 = 72 / 0;
        }
    }
}
