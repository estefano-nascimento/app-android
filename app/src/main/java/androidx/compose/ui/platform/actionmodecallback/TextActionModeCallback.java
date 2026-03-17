package androidx.compose.ui.platform.actionmodecallback;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.compose.ui.geometry.Rect;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001Bk\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u000e2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u000f\u001a\u00020\u00132\b\u0010\u0004\u001a\u0004\u0018\u00010\u00112\b\u0010\u0006\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000f\u0010\u0014J!\u0010\u0015\u001a\u00020\u00132\b\u0010\u0004\u001a\u0004\u0018\u00010\u00112\b\u0010\u0006\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\u001e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u001e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u001e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00058\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d"}, d2 = {"Landroidx/compose/ui/platform/actionmodecallback/TextActionModeCallback;", "", "Lkotlin/Function0;", "", "p0", "Landroidx/compose/ui/geometry/Rect;", "p1", "p2", "p3", "p4", "p5", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/geometry/Rect;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/Menu;", "Landroidx/compose/ui/platform/actionmodecallback/MenuItemOption;", "IsEnabledMessage", "(Landroid/view/Menu;Landroidx/compose/ui/platform/actionmodecallback/MenuItemOption;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/ActionMode;", "Landroid/view/MenuItem;", "", "(Landroid/view/ActionMode;Landroid/view/MenuItem;)Z", "IsEnabledMessageCompanion", "(Landroid/view/ActionMode;Landroid/view/Menu;)Z", "FlutterError", "(Landroid/view/Menu;)V", "Lkotlin/jvm/functions/Function0;", "ColorUtils", "ColorUtilsCompanion", "ToggleMessage", "Landroidx/compose/ui/geometry/Rect;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextActionModeCallback {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public Function0<Unit> IsEnabledMessageCompanion;
    public Function0<Unit> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final Function0<Unit> ColorUtils;
    public Function0<Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public Function0<Unit> FlutterError;
    public Rect ToggleMessage;

    private TextActionModeCallback(Function0<Unit> function0, Rect rect, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, Function0<Unit> function05) {
        this.ColorUtils = function0;
        this.ToggleMessage = rect;
        this.FlutterError = function02;
        this.IsEnabledMessage = function03;
        this.ColorUtilsCompanion = function04;
        this.IsEnabledMessageCompanion = function05;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TextActionModeCallback(Function0 function0, Rect rect, Function0 function02, Function0 function03, Function0 function04, Function0 function05, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Function0 function06 = (i & 1) != 0 ? null : function0;
        if ((i & 2) != 0) {
            Rect.Companion companion = Rect.INSTANCE;
            rect = Rect.Companion.ColorUtilsCompanion();
        }
        this(function06, rect, (i & 4) != 0 ? null : function02, (i & 8) != 0 ? null : function03, (i & 16) != 0 ? null : function04, (i & 32) != 0 ? null : function05);
    }

    public final boolean IsEnabledMessageCompanion(ActionMode p0, Menu p1) {
        if (p1 == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null menu".toString());
        }
        if (p0 == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null mode".toString());
        }
        if (this.FlutterError != null) {
            MenuItemOption menuItemOption = MenuItemOption.Copy;
            p1.add(0, menuItemOption.getColorUtilsCompanion(), menuItemOption.getColorUtils(), menuItemOption.IsEnabledMessageCompanion()).setShowAsAction(1);
        }
        if (this.IsEnabledMessage != null) {
            MenuItemOption menuItemOption2 = MenuItemOption.Paste;
            p1.add(0, menuItemOption2.getColorUtilsCompanion(), menuItemOption2.getColorUtils(), menuItemOption2.IsEnabledMessageCompanion()).setShowAsAction(1);
        }
        if (this.ColorUtilsCompanion != null) {
            MenuItemOption menuItemOption3 = MenuItemOption.Cut;
            p1.add(0, menuItemOption3.getColorUtilsCompanion(), menuItemOption3.getColorUtils(), menuItemOption3.IsEnabledMessageCompanion()).setShowAsAction(1);
        }
        if (this.IsEnabledMessageCompanion != null) {
            MenuItemOption menuItemOption4 = MenuItemOption.SelectAll;
            p1.add(0, menuItemOption4.getColorUtilsCompanion(), menuItemOption4.getColorUtils(), menuItemOption4.IsEnabledMessageCompanion()).setShowAsAction(1);
        }
        return true;
    }

    public final boolean IsEnabledMessage(ActionMode p0, MenuItem p1) {
        Intrinsics.checkNotNull(p1);
        int itemId = p1.getItemId();
        if (itemId == MenuItemOption.Copy.getColorUtilsCompanion()) {
            Function0<Unit> function0 = this.FlutterError;
            if (function0 != null) {
                function0.invoke();
            }
        } else if (itemId == MenuItemOption.Paste.getColorUtilsCompanion()) {
            Function0<Unit> function02 = this.IsEnabledMessage;
            if (function02 != null) {
                function02.invoke();
            }
        } else if (itemId == MenuItemOption.Cut.getColorUtilsCompanion()) {
            Function0<Unit> function03 = this.ColorUtilsCompanion;
            if (function03 != null) {
                function03.invoke();
            }
        } else {
            if (itemId != MenuItemOption.SelectAll.getColorUtilsCompanion()) {
                return false;
            }
            Function0<Unit> function04 = this.IsEnabledMessageCompanion;
            if (function04 != null) {
                function04.invoke();
            }
        }
        if (p0 == null) {
            return true;
        }
        p0.finish();
        return true;
    }

    public final void FlutterError(Menu p0) {
        IsEnabledMessage(p0, MenuItemOption.Copy, this.FlutterError);
        IsEnabledMessage(p0, MenuItemOption.Paste, this.IsEnabledMessage);
        IsEnabledMessage(p0, MenuItemOption.Cut, this.ColorUtilsCompanion);
        IsEnabledMessage(p0, MenuItemOption.SelectAll, this.IsEnabledMessageCompanion);
    }

    private static void IsEnabledMessage(Menu p0, MenuItemOption p1, Function0<Unit> p2) {
        if (p2 == null || p0.findItem(p1.getColorUtilsCompanion()) != null) {
            if (p2 != null || p0.findItem(p1.getColorUtilsCompanion()) == null) {
                return;
            }
            p0.removeItem(p1.getColorUtilsCompanion());
            return;
        }
        p0.add(0, p1.getColorUtilsCompanion(), p1.getColorUtils(), p1.IsEnabledMessageCompanion()).setShowAsAction(1);
    }

    public TextActionModeCallback() {
        this(null, null, null, null, null, null, 63, null);
    }
}
