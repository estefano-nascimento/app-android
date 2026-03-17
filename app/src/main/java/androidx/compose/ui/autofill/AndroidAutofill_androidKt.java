package androidx.compose.ui.autofill;

import android.util.SparseArray;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Api26Bitmap$$ExternalSyntheticApiModelOutline0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\b\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/ui/autofill/AndroidAutofill;", "Landroid/util/SparseArray;", "Landroid/view/autofill/AutofillValue;", "p0", "", "IsEnabledMessage", "(Landroidx/compose/ui/autofill/AndroidAutofill;Landroid/util/SparseArray;)V", "Landroid/view/ViewStructure;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/autofill/AndroidAutofill;Landroid/view/ViewStructure;)V"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidAutofill_androidKt {
    public static final void IsEnabledMessageCompanion(AndroidAutofill androidAutofill, ViewStructure viewStructure) {
        int iColorUtils = AutofillApi23Helper.INSTANCE.ColorUtils(viewStructure, androidAutofill.getIsEnabledMessage().IsEnabledMessageCompanion().size());
        for (Map.Entry<Integer, AutofillNode> entry : androidAutofill.getIsEnabledMessage().IsEnabledMessageCompanion().entrySet()) {
            int iIntValue = entry.getKey().intValue();
            AutofillNode value = entry.getValue();
            ViewStructure viewStructureIsEnabledMessage = AutofillApi23Helper.INSTANCE.IsEnabledMessage(viewStructure, iColorUtils);
            if (viewStructureIsEnabledMessage != null) {
                AutofillApi26Helper autofillApi26Helper = AutofillApi26Helper.INSTANCE;
                AutofillId autofillIdDb_ = AutofillApi26Helper.INSTANCE.db_(viewStructure);
                Intrinsics.checkNotNull(autofillIdDb_);
                autofillApi26Helper.dg_(viewStructureIsEnabledMessage, autofillIdDb_, iIntValue);
                AutofillApi23Helper.INSTANCE.IsEnabledMessageCompanion(viewStructureIsEnabledMessage, iIntValue, androidAutofill.getIsEnabledMessageCompanion().getContext().getPackageName(), null, null);
                AutofillApi26Helper.INSTANCE.FlutterError(viewStructureIsEnabledMessage, 1);
                AutofillApi26Helper autofillApi26Helper2 = AutofillApi26Helper.INSTANCE;
                List<AutofillType> listIsEnabledMessageCompanion = value.IsEnabledMessageCompanion();
                ArrayList arrayList = new ArrayList(listIsEnabledMessageCompanion.size());
                int size = listIsEnabledMessageCompanion.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(AndroidAutofillType_androidKt.FlutterError(listIsEnabledMessageCompanion.get(i)));
                }
                autofillApi26Helper2.ColorUtilsCompanion(viewStructureIsEnabledMessage, (String[]) arrayList.toArray(new String[0]));
                Rect rect = value.IsEnabledMessageCompanion;
                if (rect != null) {
                    int iRoundToInt = MathKt.roundToInt(rect.getColorUtils());
                    int iRoundToInt2 = MathKt.roundToInt(rect.getFlutterError());
                    AutofillApi23Helper.INSTANCE.FlutterError(viewStructureIsEnabledMessage, iRoundToInt, iRoundToInt2, 0, 0, MathKt.roundToInt(rect.getIsEnabledMessageCompanion()) - iRoundToInt, MathKt.roundToInt(rect.getIsEnabledMessage()) - iRoundToInt2);
                }
            }
            iColorUtils++;
        }
    }

    public static final void IsEnabledMessage(AndroidAutofill androidAutofill, SparseArray<AutofillValue> sparseArray) {
        Function1<String, Unit> function1ColorUtils;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            AutofillValue autofillValueDw_ = Api26Bitmap$$ExternalSyntheticApiModelOutline0.dw_(sparseArray.get(iKeyAt));
            if (AutofillApi26Helper.INSTANCE.de_(autofillValueDw_)) {
                AutofillTree isEnabledMessage = androidAutofill.getIsEnabledMessage();
                String string = AutofillApi26Helper.INSTANCE.dh_(autofillValueDw_).toString();
                AutofillNode autofillNode = isEnabledMessage.FlutterError.get(Integer.valueOf(iKeyAt));
                if (autofillNode != null && (function1ColorUtils = autofillNode.ColorUtils()) != null) {
                    function1ColorUtils.invoke(string);
                    Unit unit = Unit.INSTANCE;
                }
            } else {
                if (AutofillApi26Helper.INSTANCE.dc_(autofillValueDw_)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for date");
                }
                if (AutofillApi26Helper.INSTANCE.dd_(autofillValueDw_)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for list");
                }
                if (AutofillApi26Helper.INSTANCE.df_(autofillValueDw_)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                }
            }
        }
    }
}
