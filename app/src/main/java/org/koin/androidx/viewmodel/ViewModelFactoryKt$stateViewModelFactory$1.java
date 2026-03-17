package org.koin.androidx.viewmodel;

import android.os.Bundle;
import androidx.view.AbstractSavedStateViewModelFactory;
import androidx.view.SavedStateHandle;
import androidx.view.SavedStateRegistryOwner;
import androidx.view.ViewModel;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import org.koin.core.error.DefinitionParameterException;
import org.koin.core.parameter.DefinitionParameters;
import org.koin.core.parameter.DefinitionParametersKt;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J9\u0010\n\u001a\u00028\u0000\"\n\b\u0000\u0010\u0003*\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lorg/koin/androidx/viewmodel/ViewModelFactoryKt$stateViewModelFactory$1;", "Landroidx/lifecycle/AbstractSavedStateViewModelFactory;", "Landroidx/lifecycle/ViewModel;", "T", "", "p0", "Ljava/lang/Class;", "p1", "Landroidx/lifecycle/SavedStateHandle;", "p2", "create", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/SavedStateHandle;)Landroidx/lifecycle/ViewModel;"}, k = 1, mv = {2, 2, 0})
public final class ViewModelFactoryKt$stateViewModelFactory$1 extends AbstractSavedStateViewModelFactory {
    final /* synthetic */ Scope ColorUtils;
    final /* synthetic */ SavedStateRegistryOwner ColorUtilsCompanion;
    final /* synthetic */ ViewModelParameter IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ViewModelFactoryKt$stateViewModelFactory$1(Scope scope, ViewModelParameter viewModelParameter, SavedStateRegistryOwner savedStateRegistryOwner, SavedStateRegistryOwner savedStateRegistryOwner2, Bundle bundle) {
        super(savedStateRegistryOwner2, bundle);
        this.ColorUtils = scope;
        this.IsEnabledMessageCompanion = viewModelParameter;
        this.ColorUtilsCompanion = savedStateRegistryOwner;
    }

    public static final /* synthetic */ Object[] ColorUtils(ViewModelFactoryKt$stateViewModelFactory$1 viewModelFactoryKt$stateViewModelFactory$1, SavedStateHandle savedStateHandle) throws DefinitionParameterException {
        DefinitionParameters definitionParametersIsEnabledMessage;
        Function0<DefinitionParameters> function0 = viewModelFactoryKt$stateViewModelFactory$1.IsEnabledMessageCompanion.ColorUtilsCompanion;
        if (function0 == null || (definitionParametersIsEnabledMessage = function0.invoke()) == null) {
            definitionParametersIsEnabledMessage = DefinitionParametersKt.IsEnabledMessage();
        }
        List mutableList = ArraysKt.toMutableList(definitionParametersIsEnabledMessage.IsEnabledMessage);
        if (mutableList.size() > 4) {
            StringBuilder sb = new StringBuilder("Can't add SavedStateHandle to your definition function parameters, as you already have ");
            sb.append(mutableList.size());
            sb.append(" elements: ");
            sb.append(mutableList);
            throw new DefinitionParameterException(sb.toString());
        }
        mutableList.add(0, savedStateHandle);
        Object[] array = mutableList.toArray(new Object[0]);
        if (array != null) {
            return array;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.view.AbstractSavedStateViewModelFactory
    public final <T extends ViewModel> T create(String p0, Class<T> p1, final SavedStateHandle p2) {
        return (T) this.ColorUtils.ColorUtils(this.IsEnabledMessageCompanion.ColorUtils, this.IsEnabledMessageCompanion.IsEnabledMessageCompanion, new Function0<DefinitionParameters>() { // from class: org.koin.androidx.viewmodel.ViewModelFactoryKt$stateViewModelFactory$1$create$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final DefinitionParameters invoke() throws DefinitionParameterException {
                Object[] objArrColorUtils = ViewModelFactoryKt$stateViewModelFactory$1.ColorUtils(this.IsEnabledMessage, p2);
                return DefinitionParametersKt.IsEnabledMessageCompanion(Arrays.copyOf(objArrColorUtils, objArrColorUtils.length));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        });
    }
}
