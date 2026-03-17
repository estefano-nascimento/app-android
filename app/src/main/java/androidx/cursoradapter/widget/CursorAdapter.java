package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.FilterQueryProvider;
import android.widget.Filterable;
import androidx.cursoradapter.widget.CursorFilter;

/* JADX INFO: loaded from: classes6.dex */
public abstract class CursorAdapter extends BaseAdapter implements Filterable, CursorFilter.CursorFilterClient {
    protected Context ColorUtils;
    protected CursorFilter WakelockPlusApi;
    protected FilterQueryProvider WakelockPlusApiCompanion;
    protected boolean ColorUtilsCompanion = true;
    protected Cursor FlutterError = null;
    protected boolean Messages_gKt = false;
    protected int ToggleMessage = -1;
    protected ChangeObserver IsEnabledMessageCompanion = new ChangeObserver();
    protected DataSetObserver ToggleMessageCompanion = new MyDataSetObserver();

    public abstract void IsEnabledMessage(View view, Cursor cursor);

    public abstract View IsEnabledMessageCompanion(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    public CursorAdapter(Context context, Cursor cursor, boolean z) {
        this.ColorUtils = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.Messages_gKt || (cursor = this.FlutterError) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        Cursor cursor;
        if (!this.Messages_gKt || (cursor = this.FlutterError) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.FlutterError;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        Cursor cursor;
        if (this.Messages_gKt && (cursor = this.FlutterError) != null && cursor.moveToPosition(i)) {
            return this.FlutterError.getLong(this.ToggleMessage);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.Messages_gKt) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.FlutterError.moveToPosition(i)) {
            StringBuilder sb = new StringBuilder("couldn't move cursor to position ");
            sb.append(i);
            throw new IllegalStateException(sb.toString());
        }
        if (view == null) {
            view = IsEnabledMessageCompanion(this.ColorUtils, this.FlutterError, viewGroup);
        }
        IsEnabledMessage(view, this.FlutterError);
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.Messages_gKt) {
            return null;
        }
        this.FlutterError.moveToPosition(i);
        if (view == null) {
            view = ColorUtilsCompanion(this.ColorUtils, this.FlutterError, viewGroup);
        }
        IsEnabledMessage(view, this.FlutterError);
        return view;
    }

    public View ColorUtilsCompanion(Context context, Cursor cursor, ViewGroup viewGroup) {
        return IsEnabledMessageCompanion(context, cursor, viewGroup);
    }

    public void ColorUtilsCompanion(Cursor cursor) {
        Cursor cursorColorUtils = ColorUtils(cursor);
        if (cursorColorUtils != null) {
            cursorColorUtils.close();
        }
    }

    public Cursor ColorUtils(Cursor cursor) {
        Cursor cursor2 = this.FlutterError;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            ChangeObserver changeObserver = this.IsEnabledMessageCompanion;
            if (changeObserver != null) {
                cursor2.unregisterContentObserver(changeObserver);
            }
            DataSetObserver dataSetObserver = this.ToggleMessageCompanion;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.FlutterError = cursor;
        if (cursor != null) {
            ChangeObserver changeObserver2 = this.IsEnabledMessageCompanion;
            if (changeObserver2 != null) {
                cursor.registerContentObserver(changeObserver2);
            }
            DataSetObserver dataSetObserver2 = this.ToggleMessageCompanion;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.ToggleMessage = cursor.getColumnIndexOrThrow("_id");
            this.Messages_gKt = true;
            notifyDataSetChanged();
        } else {
            this.ToggleMessage = -1;
            this.Messages_gKt = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }

    public CharSequence IsEnabledMessage(Cursor cursor) {
        return cursor == null ? "" : cursor.toString();
    }

    public Cursor FlutterError(CharSequence charSequence) {
        FilterQueryProvider filterQueryProvider = this.WakelockPlusApiCompanion;
        return filterQueryProvider != null ? filterQueryProvider.runQuery(charSequence) : this.FlutterError;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.WakelockPlusApi == null) {
            this.WakelockPlusApi = new CursorFilter(this);
        }
        return this.WakelockPlusApi;
    }

    protected final void FlutterError() {
        Cursor cursor;
        if (!this.ColorUtilsCompanion || (cursor = this.FlutterError) == null || cursor.isClosed()) {
            return;
        }
        this.Messages_gKt = this.FlutterError.requery();
    }

    class ChangeObserver extends ContentObserver {
        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        ChangeObserver() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            CursorAdapter.this.FlutterError();
        }
    }

    class MyDataSetObserver extends DataSetObserver {
        MyDataSetObserver() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            CursorAdapter.this.Messages_gKt = true;
            CursorAdapter.this.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            CursorAdapter.this.Messages_gKt = false;
            CursorAdapter.this.notifyDataSetInvalidated();
        }
    }

    @Override // androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    public final Cursor ColorUtilsCompanion() {
        return this.FlutterError;
    }
}
