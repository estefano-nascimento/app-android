package androidx.appcompat.widget;

import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.core.content.ContextCompat;
import androidx.cursoradapter.widget.ResourceCursorAdapter;
import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.callback.Callback;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes6.dex */
class SuggestionsAdapter extends ResourceCursorAdapter implements View.OnClickListener {
    private boolean ArtificialStackFrames;
    private int CoroutineDebuggingKt;
    private final Context ICustomTabsCallback;
    private final SearchableInfo ICustomTabsCallbackDefault;
    private int ICustomTabsCallbackStubProxy;
    private int ICustomTabsCallback_Parcel;
    private ColorStateList ICustomTabsService;
    int IsEnabledMessage;
    private int WakelockPlusApiCodec;
    private final int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private int WakelockPlusApiCompanioncodec2;
    private final SearchView _BOUNDARY;
    private final WeakHashMap<String, Drawable.ConstantState> _CREATION;

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    public SuggestionsAdapter(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout());
        this.ArtificialStackFrames = false;
        this.IsEnabledMessage = 1;
        this.CoroutineDebuggingKt = -1;
        this.ICustomTabsCallbackStubProxy = -1;
        this.ICustomTabsCallback_Parcel = -1;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1;
        this.WakelockPlusApiCompanioncodec2 = -1;
        this.WakelockPlusApiCodec = -1;
        this._BOUNDARY = searchView;
        this.ICustomTabsCallbackDefault = searchableInfo;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = searchView.getSuggestionCommitIconResId();
        this.ICustomTabsCallback = context;
        this._CREATION = weakHashMap;
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    public final Cursor FlutterError(CharSequence charSequence) {
        String suggestAuthority;
        String[] strArr;
        Cursor cursorQuery;
        String string = charSequence == null ? "" : charSequence.toString();
        if (this._BOUNDARY.getVisibility() == 0 && this._BOUNDARY.getWindowVisibility() == 0) {
            try {
                SearchableInfo searchableInfo = this.ICustomTabsCallbackDefault;
                if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
                    cursorQuery = null;
                } else {
                    Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
                    String suggestPath = searchableInfo.getSuggestPath();
                    if (suggestPath != null) {
                        builderFragment.appendEncodedPath(suggestPath);
                    }
                    builderFragment.appendPath("search_suggest_query");
                    String suggestSelection = searchableInfo.getSuggestSelection();
                    if (suggestSelection != null) {
                        strArr = new String[]{string};
                    } else {
                        builderFragment.appendPath(string);
                        strArr = null;
                    }
                    builderFragment.appendQueryParameter("limit", "50");
                    cursorQuery = this.ICustomTabsCallback.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr, null);
                }
                if (cursorQuery != null) {
                    cursorQuery.getCount();
                    return cursorQuery;
                }
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        Cursor cursorColorUtilsCompanion = ColorUtilsCompanion();
        Bundle extras = cursorColorUtilsCompanion != null ? cursorColorUtilsCompanion.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        Cursor cursorColorUtilsCompanion = ColorUtilsCompanion();
        Bundle extras = cursorColorUtilsCompanion != null ? cursorColorUtilsCompanion.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    public final void ColorUtilsCompanion(Cursor cursor) {
        if (this.ArtificialStackFrames) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.ColorUtilsCompanion(cursor);
            if (cursor != null) {
                this.CoroutineDebuggingKt = cursor.getColumnIndex("suggest_text_1");
                this.ICustomTabsCallbackStubProxy = cursor.getColumnIndex("suggest_text_2");
                this.ICustomTabsCallback_Parcel = cursor.getColumnIndex("suggest_text_2_url");
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = cursor.getColumnIndex("suggest_icon_1");
                this.WakelockPlusApiCompanioncodec2 = cursor.getColumnIndex("suggest_icon_2");
                this.WakelockPlusApiCodec = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception unused) {
        }
    }

    @Override // androidx.cursoradapter.widget.ResourceCursorAdapter, androidx.cursoradapter.widget.CursorAdapter
    public final View IsEnabledMessageCompanion(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewIsEnabledMessageCompanion = super.IsEnabledMessageCompanion(context, cursor, viewGroup);
        viewIsEnabledMessageCompanion.setTag(new ChildViewCache(viewIsEnabledMessageCompanion));
        ((ImageView) viewIsEnabledMessageCompanion.findViewById(R.id.ICustomTabsCallback)).setImageResource(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        return viewIsEnabledMessageCompanion;
    }

    static final class ChildViewCache {
        public final TextView ColorUtils;
        public final TextView ColorUtilsCompanion;
        public final ImageView FlutterError;
        public final ImageView IsEnabledMessage;
        public final ImageView IsEnabledMessageCompanion;

        public ChildViewCache(View view) {
            this.ColorUtils = (TextView) view.findViewById(android.R.id.text1);
            this.ColorUtilsCompanion = (TextView) view.findViewById(android.R.id.text2);
            this.FlutterError = (ImageView) view.findViewById(android.R.id.icon1);
            this.IsEnabledMessageCompanion = (ImageView) view.findViewById(android.R.id.icon2);
            this.IsEnabledMessage = (ImageView) view.findViewById(R.id.ICustomTabsCallback);
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    public final void IsEnabledMessage(View view, Cursor cursor) {
        Drawable drawableColorUtilsCompanion;
        CharSequence charSequenceColorUtils;
        ChildViewCache childViewCache = (ChildViewCache) view.getTag();
        int i = this.WakelockPlusApiCodec;
        int i2 = i != -1 ? cursor.getInt(i) : 0;
        if (childViewCache.ColorUtils != null) {
            String strColorUtils = ColorUtils(cursor, this.CoroutineDebuggingKt);
            TextView textView = childViewCache.ColorUtils;
            textView.setText(strColorUtils);
            if (TextUtils.isEmpty(strColorUtils)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
            }
        }
        if (childViewCache.ColorUtilsCompanion != null) {
            String strColorUtils2 = ColorUtils(cursor, this.ICustomTabsCallback_Parcel);
            if (strColorUtils2 != null) {
                if (this.ICustomTabsService == null) {
                    TypedValue typedValue = new TypedValue();
                    this.ICustomTabsCallback.getTheme().resolveAttribute(R.attr.MediaBrowserCompatMediaBrowserImplBase1, typedValue, true);
                    this.ICustomTabsService = this.ICustomTabsCallback.getResources().getColorStateList(typedValue.resourceId);
                }
                SpannableString spannableString = new SpannableString(strColorUtils2);
                spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.ICustomTabsService, null), 0, strColorUtils2.length(), 33);
                charSequenceColorUtils = spannableString;
            } else {
                charSequenceColorUtils = ColorUtils(cursor, this.ICustomTabsCallbackStubProxy);
            }
            if (TextUtils.isEmpty(charSequenceColorUtils)) {
                if (childViewCache.ColorUtils != null) {
                    childViewCache.ColorUtils.setSingleLine(false);
                    childViewCache.ColorUtils.setMaxLines(2);
                }
            } else if (childViewCache.ColorUtils != null) {
                childViewCache.ColorUtils.setSingleLine(true);
                childViewCache.ColorUtils.setMaxLines(1);
            }
            TextView textView2 = childViewCache.ColorUtilsCompanion;
            textView2.setText(charSequenceColorUtils);
            if (TextUtils.isEmpty(charSequenceColorUtils)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
            }
        }
        if (childViewCache.FlutterError != null) {
            ImageView imageView = childViewCache.FlutterError;
            int i3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (i3 == -1) {
                drawableColorUtilsCompanion = null;
            } else {
                drawableColorUtilsCompanion = ColorUtilsCompanion(cursor.getString(i3));
                if (drawableColorUtilsCompanion == null) {
                    ComponentName searchActivity = this.ICustomTabsCallbackDefault.getSearchActivity();
                    String strFlattenToShortString = searchActivity.flattenToShortString();
                    if (this._CREATION.containsKey(strFlattenToShortString)) {
                        Drawable.ConstantState constantState = this._CREATION.get(strFlattenToShortString);
                        drawableColorUtilsCompanion = constantState == null ? null : constantState.newDrawable(this.ICustomTabsCallback.getResources());
                    } else {
                        drawableColorUtilsCompanion = ColorUtilsCompanion(searchActivity);
                        this._CREATION.put(strFlattenToShortString, drawableColorUtilsCompanion == null ? null : drawableColorUtilsCompanion.getConstantState());
                    }
                    if (drawableColorUtilsCompanion == null) {
                        drawableColorUtilsCompanion = this.ICustomTabsCallback.getPackageManager().getDefaultActivityIcon();
                    }
                }
            }
            IsEnabledMessageCompanion(imageView, drawableColorUtilsCompanion, 4);
        }
        if (childViewCache.IsEnabledMessageCompanion != null) {
            ImageView imageView2 = childViewCache.IsEnabledMessageCompanion;
            int i4 = this.WakelockPlusApiCompanioncodec2;
            IsEnabledMessageCompanion(imageView2, i4 != -1 ? ColorUtilsCompanion(cursor.getString(i4)) : null, 8);
        }
        int i5 = this.IsEnabledMessage;
        if (i5 == 2 || (i5 == 1 && (i2 & 1) != 0)) {
            childViewCache.IsEnabledMessage.setVisibility(0);
            childViewCache.IsEnabledMessage.setTag(childViewCache.ColorUtils.getText());
            childViewCache.IsEnabledMessage.setOnClickListener(this);
            return;
        }
        childViewCache.IsEnabledMessage.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Callback.onClick_enter(view);
        try {
            Object tag = view.getTag();
            if (tag instanceof CharSequence) {
                this._BOUNDARY.onQueryRefine((CharSequence) tag);
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    private static void IsEnabledMessageCompanion(ImageView imageView, Drawable drawable, int i) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    public final CharSequence IsEnabledMessage(Cursor cursor) {
        String strColorUtils;
        String strColorUtils2;
        if (cursor == null) {
            return null;
        }
        String strColorUtils3 = ColorUtils(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (strColorUtils3 != null) {
            return strColorUtils3;
        }
        if (this.ICustomTabsCallbackDefault.shouldRewriteQueryFromData() && (strColorUtils2 = ColorUtils(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return strColorUtils2;
        }
        if (!this.ICustomTabsCallbackDefault.shouldRewriteQueryFromText() || (strColorUtils = ColorUtils(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return strColorUtils;
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i, view, viewGroup);
        } catch (RuntimeException e) {
            View viewIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ICustomTabsCallback, ColorUtilsCompanion(), viewGroup);
            if (viewIsEnabledMessageCompanion != null) {
                ((ChildViewCache) viewIsEnabledMessageCompanion.getTag()).ColorUtils.setText(e.toString());
            }
            return viewIsEnabledMessageCompanion;
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i, view, viewGroup);
        } catch (RuntimeException e) {
            View viewColorUtilsCompanion = ColorUtilsCompanion(this.ICustomTabsCallback, ColorUtilsCompanion(), viewGroup);
            if (viewColorUtilsCompanion != null) {
                ((ChildViewCache) viewColorUtilsCompanion.getTag()).ColorUtils.setText(e.toString());
            }
            return viewColorUtilsCompanion;
        }
    }

    private Drawable ColorUtilsCompanion(String str) {
        if (str != null && !str.isEmpty() && !AdkSettings.PLATFORM_TYPE_MOBILE.equals(str)) {
            try {
                int i = Integer.parseInt(str);
                StringBuilder sb = new StringBuilder("android.resource://");
                sb.append(this.ICustomTabsCallback.getPackageName());
                sb.append("/");
                sb.append(i);
                String string = sb.toString();
                Drawable.ConstantState constantState = this._CREATION.get(string);
                Drawable drawableNewDrawable = constantState == null ? null : constantState.newDrawable();
                if (drawableNewDrawable != null) {
                    return drawableNewDrawable;
                }
                Drawable drawable = ContextCompat.getDrawable(this.ICustomTabsCallback, i);
                if (drawable != null) {
                    this._CREATION.put(string, drawable.getConstantState());
                }
                return drawable;
            } catch (Resources.NotFoundException unused) {
                return null;
            } catch (NumberFormatException unused2) {
                Drawable.ConstantState constantState2 = this._CREATION.get(str);
                drawableNewDrawable = constantState2 != null ? constantState2.newDrawable() : null;
                if (drawableNewDrawable != null) {
                    return drawableNewDrawable;
                }
                drawableNewDrawable = IsEnabledMessageCompanion(Uri.parse(str));
                if (drawableNewDrawable != null) {
                    this._CREATION.put(str, drawableNewDrawable.getConstantState());
                }
            }
        }
        return drawableNewDrawable;
    }

    private Drawable IsEnabledMessageCompanion(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return ColorUtils(uri);
                } catch (Resources.NotFoundException unused) {
                    StringBuilder sb = new StringBuilder("Resource does not exist: ");
                    sb.append(uri);
                    throw new FileNotFoundException(sb.toString());
                }
            }
            InputStream inputStreamOpenInputStream = this.ICustomTabsCallback.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                StringBuilder sb2 = new StringBuilder("Failed to open ");
                sb2.append(uri);
                throw new FileNotFoundException(sb2.toString());
            }
            try {
                return Drawable.createFromStream(inputStreamOpenInputStream, null);
            } finally {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException unused2) {
                }
            }
        } catch (FileNotFoundException e) {
            e.getMessage();
            return null;
        }
        e.getMessage();
        return null;
    }

    private Drawable ColorUtilsCompanion(ComponentName componentName) {
        PackageManager packageManager = this.ICustomTabsCallback.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, 128);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            componentName.flattenToShortString();
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static String ColorUtilsCompanion(Cursor cursor, String str) {
        return ColorUtils(cursor, cursor.getColumnIndex(str));
    }

    private static String ColorUtils(Cursor cursor, int i) {
        if (i == -1) {
            return null;
        }
        try {
            return cursor.getString(i);
        } catch (Exception unused) {
            return null;
        }
    }

    private Drawable ColorUtils(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            StringBuilder sb = new StringBuilder("No authority: ");
            sb.append(uri);
            throw new FileNotFoundException(sb.toString());
        }
        try {
            Resources resourcesForApplication = this.ICustomTabsCallback.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                StringBuilder sb2 = new StringBuilder("No path: ");
                sb2.append(uri);
                throw new FileNotFoundException(sb2.toString());
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    StringBuilder sb3 = new StringBuilder("Single path segment is not a resource ID: ");
                    sb3.append(uri);
                    throw new FileNotFoundException(sb3.toString());
                }
            } else if (size == 2) {
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            } else {
                StringBuilder sb4 = new StringBuilder("More than two path segments: ");
                sb4.append(uri);
                throw new FileNotFoundException(sb4.toString());
            }
            if (identifier == 0) {
                StringBuilder sb5 = new StringBuilder("No resource found for: ");
                sb5.append(uri);
                throw new FileNotFoundException(sb5.toString());
            }
            return resourcesForApplication.getDrawable(identifier);
        } catch (PackageManager.NameNotFoundException unused2) {
            StringBuilder sb6 = new StringBuilder("No package found for authority: ");
            sb6.append(uri);
            throw new FileNotFoundException(sb6.toString());
        }
    }
}
