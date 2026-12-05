package com.example.data.repository;

import com.example.data.local.AccountDao;
import com.example.data.local.AccountEntity;
import com.example.data.local.BudgetDao;
import com.example.data.local.BudgetEntity;
import com.example.data.local.CategoryDao;
import com.example.data.local.CategoryEntity;
import com.example.data.local.DebtDao;
import com.example.data.local.DebtEntity;
import com.example.data.local.RecurringTransactionDao;
import com.example.data.local.RecurringTransactionEntity;
import com.example.data.local.SavingsGoalDao;
import com.example.data.local.SavingsGoalEntity;
import com.example.data.local.TransactionDao;
import com.example.data.local.TransactionEntity;
import com.example.model.AccountItem;
import com.example.model.AccountType;
import com.example.model.BudgetItem;
import com.example.model.CategoryItem;
import com.example.model.DebtItem;
import com.example.model.DebtType;
import com.example.model.RecurringFrequency;
import com.example.model.RecurringTransactionItem;
import com.example.model.SavingsGoalItem;
import com.example.model.TransactionItem;
import com.example.model.TransactionType;
import com.example.util.DateTimeUtils;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010\u001bJ\u001a\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u00140\u00132\u0006\u0010#\u001a\u00020$J\u0016\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020 H\u0086@¢\u0006\u0002\u0010'J\u0016\u0010+\u001a\u00020\u00192\u0006\u0010,\u001a\u00020)H\u0086@¢\u0006\u0002\u0010-J\u0016\u0010.\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020)H\u0086@¢\u0006\u0002\u0010-J\u0012\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\u00140\u0013J\u0016\u00101\u001a\u00020\u00192\u0006\u00102\u001a\u000200H\u0086@¢\u0006\u0002\u00103J\u0016\u00104\u001a\u00020\u001d2\u0006\u00102\u001a\u000200H\u0086@¢\u0006\u0002\u00103J\u0016\u00108\u001a\u00020\u00192\u0006\u00109\u001a\u000206H\u0086@¢\u0006\u0002\u0010:J&\u0010;\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020\u00192\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020>H\u0086@¢\u0006\u0002\u0010@J(\u0010A\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020\u00192\u0006\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010\u0019H\u0086@¢\u0006\u0002\u0010EJ\u0016\u0010F\u001a\u00020\u001d2\u0006\u00109\u001a\u000206H\u0086@¢\u0006\u0002\u0010:J\u0016\u0010J\u001a\u00020\u00192\u0006\u0010K\u001a\u00020HH\u0086@¢\u0006\u0002\u0010LJ\u0016\u0010M\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020HH\u0086@¢\u0006\u0002\u0010LJ\u0016\u0010N\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020HH\u0086@¢\u0006\u0002\u0010LJ:\u0010O\u001a\u00020C2\u0006\u0010P\u001a\u00020\u00192\u0006\u0010Q\u001a\u00020>2\b\u0010R\u001a\u0004\u0018\u00010\u00192\b\u0010S\u001a\u0004\u0018\u00010T2\u0006\u0010U\u001a\u00020TH\u0086@¢\u0006\u0002\u0010VJ:\u0010W\u001a\u00020C2\u0006\u0010P\u001a\u00020\u00192\u0006\u0010Q\u001a\u00020>2\b\u0010X\u001a\u0004\u0018\u00010\u00192\b\u0010Y\u001a\u0004\u0018\u00010T2\u0006\u0010U\u001a\u00020TH\u0086@¢\u0006\u0002\u0010VJ\u0016\u0010_\u001a\u00020\u00192\u0006\u0010`\u001a\u00020[H\u0086@¢\u0006\u0002\u0010aJ\u0016\u0010b\u001a\u00020\u001d2\u0006\u0010`\u001a\u00020[H\u0086@¢\u0006\u0002\u0010aJ\u0016\u0010c\u001a\u00020\u001d2\u0006\u0010`\u001a\u00020[H\u0086@¢\u0006\u0002\u0010aJ\u001e\u0010d\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020\u00192\u0006\u0010e\u001a\u00020CH\u0086@¢\u0006\u0002\u0010fJ*\u0010g\u001a\u00020\u00192\u0006\u0010h\u001a\u00020\u00192\u0006\u0010i\u001a\u00020j2\b\b\u0002\u0010k\u001a\u00020l2\b\b\u0002\u0010m\u001a\u00020lJ\u001e\u0010n\u001a\b\u0012\u0004\u0012\u00020T0\u00142\b\b\u0002\u0010o\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010pJ \u0010q\u001a\u00020C2\u0006\u0010r\u001a\u00020\u00192\b\b\u0002\u0010o\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010sJ\f\u0010t\u001a\u00020\u0015*\u00020uH\u0002J\f\u0010v\u001a\u00020u*\u00020\u0015H\u0002J\f\u0010t\u001a\u00020 *\u00020wH\u0002J\f\u0010v\u001a\u00020w*\u00020 H\u0002J\f\u0010t\u001a\u00020)*\u00020xH\u0002J\f\u0010v\u001a\u00020x*\u00020)H\u0002J\f\u0010t\u001a\u000206*\u00020yH\u0002J\f\u0010v\u001a\u00020y*\u000206H\u0002J\f\u0010t\u001a\u00020H*\u00020zH\u0002J\f\u0010v\u001a\u00020z*\u00020HH\u0002J\f\u0010t\u001a\u00020[*\u00020{H\u0002J\f\u0010v\u001a\u00020{*\u00020[H\u0002J\u0017\u0010|\u001a\u00020}2\u0006\u0010~\u001a\u00020\u007fH\u0086@¢\u0006\u0003\u0010\u0080\u0001J\u0010\u0010\u0081\u0001\u001a\u00020\u001dH\u0086@¢\u0006\u0003\u0010\u0082\u0001J\"\u0010\u0083\u0001\u001a\u00020\u001d2\u0007\u0010\u0084\u0001\u001a\u00020}2\u0007\u0010\u0085\u0001\u001a\u00020CH\u0086@¢\u0006\u0003\u0010\u0086\u0001J+\u0010\u0087\u0001\u001a\u00020l2\u000e\u0010\u0088\u0001\u001a\t\u0012\u0005\u0012\u00030\u0089\u00010\u00142\t\b\u0002\u0010\u008a\u0001\u001a\u00020CH\u0086@¢\u0006\u0003\u0010\u008b\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u001d\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0017R\u001d\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0017R\u001d\u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020H0\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\u0017R\u001d\u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020[0\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010\u0017R\u001d\u0010]\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020[0\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b^\u0010\u0017¨\u0006\u008c\u0001"}, d2 = {"Lcom/example/data/repository/TakaPulseRepository;", "", "accountDao", "Lcom/example/data/local/AccountDao;", "categoryDao", "Lcom/example/data/local/CategoryDao;", "transactionDao", "Lcom/example/data/local/TransactionDao;", "budgetDao", "Lcom/example/data/local/BudgetDao;", "debtDao", "Lcom/example/data/local/DebtDao;", "recurringTransactionDao", "Lcom/example/data/local/RecurringTransactionDao;", "savingsGoalDao", "Lcom/example/data/local/SavingsGoalDao;", "<init>", "(Lcom/example/data/local/AccountDao;Lcom/example/data/local/CategoryDao;Lcom/example/data/local/TransactionDao;Lcom/example/data/local/BudgetDao;Lcom/example/data/local/DebtDao;Lcom/example/data/local/RecurringTransactionDao;Lcom/example/data/local/SavingsGoalDao;)V", "allAccounts", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/model/AccountItem;", "getAllAccounts", "()Lkotlinx/coroutines/flow/Flow;", "insertAccount", "", "account", "(Lcom/example/model/AccountItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAccount", "", "deleteAccount", "allCategories", "Lcom/example/model/CategoryItem;", "getAllCategories", "getCategoriesByType", "type", "Lcom/example/model/TransactionType;", "insertCategory", "category", "(Lcom/example/model/CategoryItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "allTransactions", "Lcom/example/model/TransactionItem;", "getAllTransactions", "addTransaction", "transaction", "(Lcom/example/model/TransactionItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTransaction", "getBudgetsWithSpent", "Lcom/example/model/BudgetItem;", "insertOrUpdateBudget", "budget", "(Lcom/example/model/BudgetItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteBudget", "allDebts", "Lcom/example/model/DebtItem;", "getAllDebts", "insertDebt", "debt", "(Lcom/example/model/DebtItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDebtSettlement", "id", "paidAmount", "", "currentRemaining", "(JDDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDebtReminder", "hasReminder", "", "reminderTime", "(JZLjava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteDebt", "allSavingsGoals", "Lcom/example/model/SavingsGoalItem;", "getAllSavingsGoals", "insertSavingsGoal", "goal", "(Lcom/example/model/SavingsGoalItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSavingsGoal", "deleteSavingsGoal", "depositToSavingsGoal", "goalId", "amount", "fromAccountId", "fromAccountName", "", "note", "(JDLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withdrawFromSavingsGoal", "toAccountId", "toAccountName", "allRecurringTransactions", "Lcom/example/model/RecurringTransactionItem;", "getAllRecurringTransactions", "activeRecurringTransactions", "getActiveRecurringTransactions", "insertRecurring", "item", "(Lcom/example/model/RecurringTransactionItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateRecurring", "deleteRecurring", "setRecurringActive", "isActive", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "calculateNextDueDate", "baseTimestamp", "frequency", "Lcom/example/model/RecurringFrequency;", "intervalDays", "", "dayOfMonth", "processDueRecurringTransactions", "currentTime", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "manuallyProcessRecurringTransaction", "recurringId", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toDomain", "Lcom/example/data/local/AccountEntity;", "toEntity", "Lcom/example/data/local/CategoryEntity;", "Lcom/example/data/local/TransactionEntity;", "Lcom/example/data/local/DebtEntity;", "Lcom/example/data/local/SavingsGoalEntity;", "Lcom/example/data/local/RecurringTransactionEntity;", "getFullBackupData", "Lcom/example/util/BackupDataBundle;", "metadata", "Lcom/example/util/BackupMetadata;", "(Lcom/example/util/BackupMetadata;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAllDemoDataAndResetToZero", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreBackupBundle", "bundle", "overwrite", "(Lcom/example/util/BackupDataBundle;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "importCsvTransactions", "parsedList", "Lcom/example/util/ParsedCsvTransaction;", "updateBalances", "(Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class TakaPulseRepository {
    public static final int $stable = 8;
    private final AccountDao accountDao;
    private final Flow<List<RecurringTransactionItem>> activeRecurringTransactions;
    private final Flow<List<AccountItem>> allAccounts;
    private final Flow<List<CategoryItem>> allCategories;
    private final Flow<List<DebtItem>> allDebts;
    private final Flow<List<RecurringTransactionItem>> allRecurringTransactions;
    private final Flow<List<SavingsGoalItem>> allSavingsGoals;
    private final Flow<List<TransactionItem>> allTransactions;
    private final BudgetDao budgetDao;
    private final CategoryDao categoryDao;
    private final DebtDao debtDao;
    private final RecurringTransactionDao recurringTransactionDao;
    private final SavingsGoalDao savingsGoalDao;
    private final TransactionDao transactionDao;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* loaded from: /tmp/apk_res/resources/classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;
        public static final int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TransactionType.values().length];
            try {
                iArr[TransactionType.EXPENSE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[TransactionType.INCOME.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[TransactionType.TRANSFER.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[RecurringFrequency.values().length];
            try {
                iArr2[RecurringFrequency.DAILY.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[RecurringFrequency.WEEKLY.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[RecurringFrequency.MONTHLY.ordinal()] = 3;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[RecurringFrequency.YEARLY.ordinal()] = 4;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[RecurringFrequency.CUSTOM_DAYS.ordinal()] = 5;
            } catch (NoSuchFieldError e8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TakaPulseRepository(AccountDao accountDao, CategoryDao categoryDao, TransactionDao transactionDao, BudgetDao budgetDao, DebtDao debtDao, RecurringTransactionDao recurringTransactionDao, SavingsGoalDao savingsGoalDao) {
        Intrinsics.checkNotNullParameter(accountDao, "accountDao");
        Intrinsics.checkNotNullParameter(categoryDao, "categoryDao");
        Intrinsics.checkNotNullParameter(transactionDao, "transactionDao");
        Intrinsics.checkNotNullParameter(budgetDao, "budgetDao");
        Intrinsics.checkNotNullParameter(debtDao, "debtDao");
        Intrinsics.checkNotNullParameter(recurringTransactionDao, "recurringTransactionDao");
        Intrinsics.checkNotNullParameter(savingsGoalDao, "savingsGoalDao");
        this.accountDao = accountDao;
        this.categoryDao = categoryDao;
        this.transactionDao = transactionDao;
        this.budgetDao = budgetDao;
        this.debtDao = debtDao;
        this.recurringTransactionDao = recurringTransactionDao;
        this.savingsGoalDao = savingsGoalDao;
        final Flow<List<AccountEntity>> allAccounts = this.accountDao.getAllAccounts();
        this.allAccounts = new Flow<List<? extends AccountItem>>(allAccounts, this) { // from class: com.example.data.repository.TakaPulseRepository$special$$inlined$map$1
            final Flow $this_unsafeTransform$inlined;
            final TakaPulseRepository this$0;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.example.data.repository.TakaPulseRepository$special$$inlined$map$1$2, reason: invalid class name */
            /* loaded from: /tmp/apk_res/resources/classes10.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final FlowCollector $this_unsafeFlow;
                final TakaPulseRepository this$0;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.example.data.repository.TakaPulseRepository$special$$inlined$map$1$2", f = "TakaPulseRepository.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1\\1\\49\\0"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.example.data.repository.TakaPulseRepository$special$$inlined$map$1$2$1, reason: invalid class name */
                /* loaded from: /tmp/apk_res/resources/classes10.dex */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;
                    final AnonymousClass2 this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(AnonymousClass2 anonymousClass2, Continuation continuation) {
                        super(continuation);
                        this.this$0 = anonymousClass2;
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.emit(null, (Continuation) this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, TakaPulseRepository takaPulseRepository) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = takaPulseRepository;
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof com.example.data.repository.TakaPulseRepository$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L14
                        r0 = r8
                        com.example.data.repository.TakaPulseRepository$special$$inlined$map$1$2$1 r0 = (com.example.data.repository.TakaPulseRepository$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r1 = r1 & r2
                        if (r1 == 0) goto L14
                        int r8 = r0.label
                        int r8 = r8 + r2
                        r0.label = r8
                        goto L19
                    L14:
                        com.example.data.repository.TakaPulseRepository$special$$inlined$map$1$2$1 r0 = new com.example.data.repository.TakaPulseRepository$special$$inlined$map$1$2$1
                        r0.<init>(r6, r8)
                    L19:
                        java.lang.Object r8 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        switch(r2) {
                            case 0: goto L3e;
                            case 1: goto L2c;
                            default: goto L24;
                        }
                    L24:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L2c:
                        int r7 = r0.I$0
                        java.lang.Object r7 = r0.L$3
                        kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                        java.lang.Object r7 = r0.L$2
                        java.lang.Object r7 = r0.L$1
                        com.example.data.repository.TakaPulseRepository$special$$inlined$map$1$2$1 r7 = (com.example.data.repository.TakaPulseRepository$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r7
                        java.lang.Object r7 = r0.L$0
                        kotlin.ResultKt.throwOnFailure(r8)
                        goto L99
                    L3e:
                        kotlin.ResultKt.throwOnFailure(r8)
                        kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
                        r2 = r0
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        r2 = r7
                        java.util.List r2 = (java.util.List) r2
                        java.lang.Iterable r2 = (java.lang.Iterable) r2
                        java.util.ArrayList r3 = new java.util.ArrayList
                        r4 = 10
                        int r4 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r4)
                        r3.<init>(r4)
                        java.util.Collection r3 = (java.util.Collection) r3
                        java.util.Iterator r2 = r2.iterator()
                    L5c:
                        boolean r4 = r2.hasNext()
                        if (r4 == 0) goto L72
                        java.lang.Object r4 = r2.next()
                        com.example.data.local.AccountEntity r4 = (com.example.data.local.AccountEntity) r4
                        com.example.data.repository.TakaPulseRepository r5 = r6.this$0
                        com.example.model.AccountItem r4 = com.example.data.repository.TakaPulseRepository.access$toDomain(r5, r4)
                        r3.add(r4)
                        goto L5c
                    L72:
                        java.util.List r3 = (java.util.List) r3
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                        r0.L$0 = r2
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                        r0.L$1 = r2
                        java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                        r0.L$2 = r7
                        java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                        r0.L$3 = r7
                        r7 = 0
                        r0.I$0 = r7
                        r7 = 1
                        r0.label = r7
                        java.lang.Object r7 = r8.emit(r3, r0)
                        if (r7 != r1) goto L99
                        return r1
                    L99:
                        kotlin.Unit r7 = kotlin.Unit.INSTANCE
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.example.data.repository.TakaPulseRepository$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            {
                this.$this_unsafeTransform$inlined = allAccounts;
                this.this$0 = this;
            }

            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object collect = this.$this_unsafeTransform$inlined.collect(new AnonymousClass2(flowCollector, this.this$0), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }
        };
        final Flow<List<CategoryEntity>> allCategories = this.categoryDao.getAllCategories();
        this.allCategories = new Flow<List<? extends CategoryItem>>(allCategories, this) { // from class: com.example.data.repository.TakaPulseRepository$special$$inlined$map$2
            final Flow $this_unsafeTransform$inlined;
            final TakaPulseRepository this$0;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.example.data.repository.TakaPulseRepository$special$$inlined$map$2$2, reason: invalid class name */
            /* loaded from: /tmp/apk_res/resources/classes10.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final FlowCollector $this_unsafeFlow;
                final TakaPulseRepository this$0;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.example.data.repository.TakaPulseRepository$special$$inlined$map$2$2", f = "TakaPulseRepository.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1\\1\\49\\0"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.example.data.repository.TakaPulseRepository$special$$inlined$map$2$2$1, reason: invalid class name */
                /* loaded from: /tmp/apk_res/resources/classes10.dex */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;
                    final AnonymousClass2 this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(AnonymousClass2 anonymousClass2, Continuation continuation) {
                        super(continuation);
                        this.this$0 = anonymousClass2;
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.emit(null, (Continuation) this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, TakaPulseRepository takaPulseRepository) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = takaPulseRepository;
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof com.example.data.repository.TakaPulseRepository$special$$inlined$map$2.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L14
                        r0 = r8
                        com.example.data.repository.TakaPulseRepository$special$$inlined$map$2$2$1 r0 = (com.example.data.repository.TakaPulseRepository$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r1 = r1 & r2
                        if (r1 == 0) goto L14
                        int r8 = r0.label
                        int r8 = r8 + r2
                        r0.label = r8
                        goto L19
                    L14:
                        com.example.data.repository.TakaPulseRepository$special$$inlined$map$2$2$1 r0 = new com.example.data.repository.TakaPulseRepository$special$$inlined$map$2$2$1
                        r0.<init>(r6, r8)
                    L19:
                        java.lang.Object r8 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        switch(r2) {
                            case 0: goto L3e;
                            case 1: goto L2c;
                            default: goto L24;
                        }
                    L24:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L2c:
                        int r7 = r0.I$0
                        java.lang.Object r7 = r0.L$3
                        kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                        java.lang.Object r7 = r0.L$2
                        java.lang.Object r7 = r0.L$1
                        com.example.data.repository.TakaPulseRepository$special$$inlined$map$2$2$1 r7 = (com.example.data.repository.TakaPulseRepository$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r7
                        java.lang.Object r7 = r0.L$0
                        kotlin.ResultKt.throwOnFailure(r8)
                        goto L99
                    L3e:
                        kotlin.ResultKt.throwOnFailure(r8)
                        kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
                        r2 = r0
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        r2 = r7
                        java.util.List r2 = (java.util.List) r2
                        java.lang.Iterable r2 = (java.lang.Iterable) r2
                        java.util.ArrayList r3 = new java.util.ArrayList
                        r4 = 10
                        int r4 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r4)
                        r3.<init>(r4)
                        java.util.Collection r3 = (java.util.Collection) r3
                        java.util.Iterator r2 = r2.iterator()
                    L5c:
                        boolean r4 = r2.hasNext()
                        if (r4 == 0) goto L72
                        java.lang.Object r4 = r2.next()
                        com.example.data.local.CategoryEntity r4 = (com.example.data.local.CategoryEntity) r4
                        com.example.data.repository.TakaPulseRepository r5 = r6.this$0
                        com.example.model.CategoryItem r4 = com.example.data.repository.TakaPulseRepository.access$toDomain(r5, r4)
                        r3.add(r4)
                        goto L5c
                    L72:
                        java.util.List r3 = (java.util.List) r3
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                        r0.L$0 = r2
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                        r0.L$1 = r2
                        java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                        r0.L$2 = r7
                        java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                        r0.L$3 = r7
                        r7 = 0
                        r0.I$0 = r7
                        r7 = 1
                        r0.label = r7
                        java.lang.Object r7 = r8.emit(r3, r0)
                        if (r7 != r1) goto L99
                        return r1
                    L99:
                        kotlin.Unit r7 = kotlin.Unit.INSTANCE
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.example.data.repository.TakaPulseRepository$special$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            {
                this.$this_unsafeTransform$inlined = allCategories;
                this.this$0 = this;
            }

            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object collect = this.$this_unsafeTransform$inlined.collect(new AnonymousClass2(flowCollector, this.this$0), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }
        };
        final Flow<List<TransactionEntity>> allTransactions = this.transactionDao.getAllTransactions();
        this.allTransactions = new Flow<List<? extends TransactionItem>>(allTransactions, this) { // from class: com.example.data.repository.TakaPulseRepository$special$$inlined$map$3
            final Flow $this_unsafeTransform$inlined;
            final TakaPulseRepository this$0;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.example.data.repository.TakaPulseRepository$special$$inlined$map$3$2, reason: invalid class name */
            /* loaded from: /tmp/apk_res/resources/classes10.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final FlowCollector $this_unsafeFlow;
                final TakaPulseRepository this$0;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.example.data.repository.TakaPulseRepository$special$$inlined$map$3$2", f = "TakaPulseRepository.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1\\1\\49\\0"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.example.data.repository.TakaPulseRepository$special$$inlined$map$3$2$1, reason: invalid class name */
                /* loaded from: /tmp/apk_res/resources/classes10.dex */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;
                    final AnonymousClass2 this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(AnonymousClass2 anonymousClass2, Continuation continuation) {
                        super(continuation);
                        this.this$0 = anonymousClass2;
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.emit(null, (Continuation) this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, TakaPulseRepository takaPulseRepository) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = takaPulseRepository;
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof com.example.data.repository.TakaPulseRepository$special$$inlined$map$3.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L14
                        r0 = r8
                        com.example.data.repository.TakaPulseRepository$special$$inlined$map$3$2$1 r0 = (com.example.data.repository.TakaPulseRepository$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r1 = r1 & r2
                        if (r1 == 0) goto L14
                        int r8 = r0.label
                        int r8 = r8 + r2
                        r0.label = r8
                        goto L19
                    L14:
                        com.example.data.repository.TakaPulseRepository$special$$inlined$map$3$2$1 r0 = new com.example.data.repository.TakaPulseRepository$special$$inlined$map$3$2$1
                        r0.<init>(r6, r8)
                    L19:
                        java.lang.Object r8 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        switch(r2) {
                            case 0: goto L3e;
                            case 1: goto L2c;
                            default: goto L24;
                        }
                    L24:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L2c:
                        int r7 = r0.I$0
                        java.lang.Object r7 = r0.L$3
                        kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                        java.lang.Object r7 = r0.L$2
                        java.lang.Object r7 = r0.L$1
                        com.example.data.repository.TakaPulseRepository$special$$inlined$map$3$2$1 r7 = (com.example.data.repository.TakaPulseRepository$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r7
                        java.lang.Object r7 = r0.L$0
                        kotlin.ResultKt.throwOnFailure(r8)
                        goto L99
                    L3e:
                        kotlin.ResultKt.throwOnFailure(r8)
                        kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
                        r2 = r0
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        r2 = r7
                        java.util.List r2 = (java.util.List) r2
                        java.lang.Iterable r2 = (java.lang.Iterable) r2
                        java.util.ArrayList r3 = new java.util.ArrayList
                        r4 = 10
                        int r4 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r4)
                        r3.<init>(r4)
                        java.util.Collection r3 = (java.util.Collection) r3
                        java.util.Iterator r2 = r2.iterator()
                    L5c:
                        boolean r4 = r2.hasNext()
                        if (r4 == 0) goto L72
                        java.lang.Object r4 = r2.next()
                        com.example.data.local.TransactionEntity r4 = (com.example.data.local.TransactionEntity) r4
                        com.example.data.repository.TakaPulseRepository r5 = r6.this$0
                        com.example.model.TransactionItem r4 = com.example.data.repository.TakaPulseRepository.access$toDomain(r5, r4)
                        r3.add(r4)
                        goto L5c
                    L72:
                        java.util.List r3 = (java.util.List) r3
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                        r0.L$0 = r2
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                        r0.L$1 = r2
                        java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                        r0.L$2 = r7
                        java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                        r0.L$3 = r7
                        r7 = 0
                        r0.I$0 = r7
                        r7 = 1
                        r0.label = r7
                        java.lang.Object r7 = r8.emit(r3, r0)
                        if (r7 != r1) goto L99
                        return r1
                    L99:
                        kotlin.Unit r7 = kotlin.Unit.INSTANCE
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.example.data.repository.TakaPulseRepository$special$$inlined$map$3.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            {
                this.$this_unsafeTransform$inlined = allTransactions;
                this.this$0 = this;
            }

            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object collect = this.$this_unsafeTransform$inlined.collect(new AnonymousClass2(flowCollector, this.this$0), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }
        };
        final Flow<List<DebtEntity>> allDebts = this.debtDao.getAllDebts();
        this.allDebts = new Flow<List<? extends DebtItem>>(allDebts, this) { // from class: com.example.data.repository.TakaPulseRepository$special$$inlined$map$4
            final Flow $this_unsafeTransform$inlined;
            final TakaPulseRepository this$0;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.example.data.repository.TakaPulseRepository$special$$inlined$map$4$2, reason: invalid class name */
            /* loaded from: /tmp/apk_res/resources/classes10.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final FlowCollector $this_unsafeFlow;
                final TakaPulseRepository this$0;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.example.data.repository.TakaPulseRepository$special$$inlined$map$4$2", f = "TakaPulseRepository.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1\\1\\49\\0"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.example.data.repository.TakaPulseRepository$special$$inlined$map$4$2$1, reason: invalid class name */
                /* loaded from: /tmp/apk_res/resources/classes10.dex */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;
                    final AnonymousClass2 this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(AnonymousClass2 anonymousClass2, Continuation continuation) {
                        super(continuation);
                        this.this$0 = anonymousClass2;
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.emit(null, (Continuation) this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, TakaPulseRepository takaPulseRepository) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = takaPulseRepository;
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof com.example.data.repository.TakaPulseRepository$special$$inlined$map$4.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L14
                        r0 = r8
                        com.example.data.repository.TakaPulseRepository$special$$inlined$map$4$2$1 r0 = (com.example.data.repository.TakaPulseRepository$special$$inlined$map$4.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r1 = r1 & r2
                        if (r1 == 0) goto L14
                        int r8 = r0.label
                        int r8 = r8 + r2
                        r0.label = r8
                        goto L19
                    L14:
                        com.example.data.repository.TakaPulseRepository$special$$inlined$map$4$2$1 r0 = new com.example.data.repository.TakaPulseRepository$special$$inlined$map$4$2$1
                        r0.<init>(r6, r8)
                    L19:
                        java.lang.Object r8 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        switch(r2) {
                            case 0: goto L3e;
                            case 1: goto L2c;
                            default: goto L24;
                        }
                    L24:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L2c:
                        int r7 = r0.I$0
                        java.lang.Object r7 = r0.L$3
                        kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                        java.lang.Object r7 = r0.L$2
                        java.lang.Object r7 = r0.L$1
                        com.example.data.repository.TakaPulseRepository$special$$inlined$map$4$2$1 r7 = (com.example.data.repository.TakaPulseRepository$special$$inlined$map$4.AnonymousClass2.AnonymousClass1) r7
                        java.lang.Object r7 = r0.L$0
                        kotlin.ResultKt.throwOnFailure(r8)
                        goto L99
                    L3e:
                        kotlin.ResultKt.throwOnFailure(r8)
                        kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
                        r2 = r0
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        r2 = r7
                        java.util.List r2 = (java.util.List) r2
                        java.lang.Iterable r2 = (java.lang.Iterable) r2
                        java.util.ArrayList r3 = new java.util.ArrayList
                        r4 = 10
                        int r4 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r4)
                        r3.<init>(r4)
                        java.util.Collection r3 = (java.util.Collection) r3
                        java.util.Iterator r2 = r2.iterator()
                    L5c:
                        boolean r4 = r2.hasNext()
                        if (r4 == 0) goto L72
                        java.lang.Object r4 = r2.next()
                        com.example.data.local.DebtEntity r4 = (com.example.data.local.DebtEntity) r4
                        com.example.data.repository.TakaPulseRepository r5 = r6.this$0
                        com.example.model.DebtItem r4 = com.example.data.repository.TakaPulseRepository.access$toDomain(r5, r4)
                        r3.add(r4)
                        goto L5c
                    L72:
                        java.util.List r3 = (java.util.List) r3
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                        r0.L$0 = r2
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                        r0.L$1 = r2
                        java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                        r0.L$2 = r7
                        java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                        r0.L$3 = r7
                        r7 = 0
                        r0.I$0 = r7
                        r7 = 1
                        r0.label = r7
                        java.lang.Object r7 = r8.emit(r3, r0)
                        if (r7 != r1) goto L99
                        return r1
                    L99:
                        kotlin.Unit r7 = kotlin.Unit.INSTANCE
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.example.data.repository.TakaPulseRepository$special$$inlined$map$4.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            {
                this.$this_unsafeTransform$inlined = allDebts;
                this.this$0 = this;
            }

            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object collect = this.$this_unsafeTransform$inlined.collect(new AnonymousClass2(flowCollector, this.this$0), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }
        };
        final Flow<List<SavingsGoalEntity>> allGoals = this.savingsGoalDao.getAllGoals();
        this.allSavingsGoals = new Flow<List<? extends SavingsGoalItem>>(allGoals, this) { // from class: com.example.data.repository.TakaPulseRepository$special$$inlined$map$5
            final Flow $this_unsafeTransform$inlined;
            final TakaPulseRepository this$0;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.example.data.repository.TakaPulseRepository$special$$inlined$map$5$2, reason: invalid class name */
            /* loaded from: /tmp/apk_res/resources/classes10.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final FlowCollector $this_unsafeFlow;
                final TakaPulseRepository this$0;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.example.data.repository.TakaPulseRepository$special$$inlined$map$5$2", f = "TakaPulseRepository.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1\\1\\49\\0"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.example.data.repository.TakaPulseRepository$special$$inlined$map$5$2$1, reason: invalid class name */
                /* loaded from: /tmp/apk_res/resources/classes10.dex */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;
                    final AnonymousClass2 this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(AnonymousClass2 anonymousClass2, Continuation continuation) {
                        super(continuation);
                        this.this$0 = anonymousClass2;
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.emit(null, (Continuation) this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, TakaPulseRepository takaPulseRepository) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = takaPulseRepository;
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof com.example.data.repository.TakaPulseRepository$special$$inlined$map$5.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L14
                        r0 = r8
                        com.example.data.repository.TakaPulseRepository$special$$inlined$map$5$2$1 r0 = (com.example.data.repository.TakaPulseRepository$special$$inlined$map$5.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r1 = r1 & r2
                        if (r1 == 0) goto L14
                        int r8 = r0.label
                        int r8 = r8 + r2
                        r0.label = r8
                        goto L19
                    L14:
                        com.example.data.repository.TakaPulseRepository$special$$inlined$map$5$2$1 r0 = new com.example.data.repository.TakaPulseRepository$special$$inlined$map$5$2$1
                        r0.<init>(r6, r8)
                    L19:
                        java.lang.Object r8 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        switch(r2) {
                            case 0: goto L3e;
                            case 1: goto L2c;
                            default: goto L24;
                        }
                    L24:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L2c:
                        int r7 = r0.I$0
                        java.lang.Object r7 = r0.L$3
                        kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                        java.lang.Object r7 = r0.L$2
                        java.lang.Object r7 = r0.L$1
                        com.example.data.repository.TakaPulseRepository$special$$inlined$map$5$2$1 r7 = (com.example.data.repository.TakaPulseRepository$special$$inlined$map$5.AnonymousClass2.AnonymousClass1) r7
                        java.lang.Object r7 = r0.L$0
                        kotlin.ResultKt.throwOnFailure(r8)
                        goto L99
                    L3e:
                        kotlin.ResultKt.throwOnFailure(r8)
                        kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
                        r2 = r0
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        r2 = r7
                        java.util.List r2 = (java.util.List) r2
                        java.lang.Iterable r2 = (java.lang.Iterable) r2
                        java.util.ArrayList r3 = new java.util.ArrayList
                        r4 = 10
                        int r4 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r4)
                        r3.<init>(r4)
                        java.util.Collection r3 = (java.util.Collection) r3
                        java.util.Iterator r2 = r2.iterator()
                    L5c:
                        boolean r4 = r2.hasNext()
                        if (r4 == 0) goto L72
                        java.lang.Object r4 = r2.next()
                        com.example.data.local.SavingsGoalEntity r4 = (com.example.data.local.SavingsGoalEntity) r4
                        com.example.data.repository.TakaPulseRepository r5 = r6.this$0
                        com.example.model.SavingsGoalItem r4 = com.example.data.repository.TakaPulseRepository.access$toDomain(r5, r4)
                        r3.add(r4)
                        goto L5c
                    L72:
                        java.util.List r3 = (java.util.List) r3
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                        r0.L$0 = r2
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                        r0.L$1 = r2
                        java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                        r0.L$2 = r7
                        java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                        r0.L$3 = r7
                        r7 = 0
                        r0.I$0 = r7
                        r7 = 1
                        r0.label = r7
                        java.lang.Object r7 = r8.emit(r3, r0)
                        if (r7 != r1) goto L99
                        return r1
                    L99:
                        kotlin.Unit r7 = kotlin.Unit.INSTANCE
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.example.data.repository.TakaPulseRepository$special$$inlined$map$5.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            {
                this.$this_unsafeTransform$inlined = allGoals;
                this.this$0 = this;
            }

            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object collect = this.$this_unsafeTransform$inlined.collect(new AnonymousClass2(flowCollector, this.this$0), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }
        };
        final Flow<List<RecurringTransactionEntity>> allRecurring = this.recurringTransactionDao.getAllRecurring();
        this.allRecurringTransactions = new Flow<List<? extends RecurringTransactionItem>>(allRecurring, this) { // from class: com.example.data.repository.TakaPulseRepository$special$$inlined$map$6
            final Flow $this_unsafeTransform$inlined;
            final TakaPulseRepository this$0;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.example.data.repository.TakaPulseRepository$special$$inlined$map$6$2, reason: invalid class name */
            /* loaded from: /tmp/apk_res/resources/classes10.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final FlowCollector $this_unsafeFlow;
                final TakaPulseRepository this$0;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.example.data.repository.TakaPulseRepository$special$$inlined$map$6$2", f = "TakaPulseRepository.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1\\1\\49\\0"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.example.data.repository.TakaPulseRepository$special$$inlined$map$6$2$1, reason: invalid class name */
                /* loaded from: /tmp/apk_res/resources/classes10.dex */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;
                    final AnonymousClass2 this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(AnonymousClass2 anonymousClass2, Continuation continuation) {
                        super(continuation);
                        this.this$0 = anonymousClass2;
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.emit(null, (Continuation) this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, TakaPulseRepository takaPulseRepository) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = takaPulseRepository;
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof com.example.data.repository.TakaPulseRepository$special$$inlined$map$6.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L14
                        r0 = r8
                        com.example.data.repository.TakaPulseRepository$special$$inlined$map$6$2$1 r0 = (com.example.data.repository.TakaPulseRepository$special$$inlined$map$6.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r1 = r1 & r2
                        if (r1 == 0) goto L14
                        int r8 = r0.label
                        int r8 = r8 + r2
                        r0.label = r8
                        goto L19
                    L14:
                        com.example.data.repository.TakaPulseRepository$special$$inlined$map$6$2$1 r0 = new com.example.data.repository.TakaPulseRepository$special$$inlined$map$6$2$1
                        r0.<init>(r6, r8)
                    L19:
                        java.lang.Object r8 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        switch(r2) {
                            case 0: goto L3e;
                            case 1: goto L2c;
                            default: goto L24;
                        }
                    L24:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L2c:
                        int r7 = r0.I$0
                        java.lang.Object r7 = r0.L$3
                        kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                        java.lang.Object r7 = r0.L$2
                        java.lang.Object r7 = r0.L$1
                        com.example.data.repository.TakaPulseRepository$special$$inlined$map$6$2$1 r7 = (com.example.data.repository.TakaPulseRepository$special$$inlined$map$6.AnonymousClass2.AnonymousClass1) r7
                        java.lang.Object r7 = r0.L$0
                        kotlin.ResultKt.throwOnFailure(r8)
                        goto L99
                    L3e:
                        kotlin.ResultKt.throwOnFailure(r8)
                        kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
                        r2 = r0
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        r2 = r7
                        java.util.List r2 = (java.util.List) r2
                        java.lang.Iterable r2 = (java.lang.Iterable) r2
                        java.util.ArrayList r3 = new java.util.ArrayList
                        r4 = 10
                        int r4 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r4)
                        r3.<init>(r4)
                        java.util.Collection r3 = (java.util.Collection) r3
                        java.util.Iterator r2 = r2.iterator()
                    L5c:
                        boolean r4 = r2.hasNext()
                        if (r4 == 0) goto L72
                        java.lang.Object r4 = r2.next()
                        com.example.data.local.RecurringTransactionEntity r4 = (com.example.data.local.RecurringTransactionEntity) r4
                        com.example.data.repository.TakaPulseRepository r5 = r6.this$0
                        com.example.model.RecurringTransactionItem r4 = com.example.data.repository.TakaPulseRepository.access$toDomain(r5, r4)
                        r3.add(r4)
                        goto L5c
                    L72:
                        java.util.List r3 = (java.util.List) r3
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                        r0.L$0 = r2
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                        r0.L$1 = r2
                        java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                        r0.L$2 = r7
                        java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                        r0.L$3 = r7
                        r7 = 0
                        r0.I$0 = r7
                        r7 = 1
                        r0.label = r7
                        java.lang.Object r7 = r8.emit(r3, r0)
                        if (r7 != r1) goto L99
                        return r1
                    L99:
                        kotlin.Unit r7 = kotlin.Unit.INSTANCE
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.example.data.repository.TakaPulseRepository$special$$inlined$map$6.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            {
                this.$this_unsafeTransform$inlined = allRecurring;
                this.this$0 = this;
            }

            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object collect = this.$this_unsafeTransform$inlined.collect(new AnonymousClass2(flowCollector, this.this$0), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }
        };
        final Flow<List<RecurringTransactionEntity>> activeRecurring = this.recurringTransactionDao.getActiveRecurring();
        this.activeRecurringTransactions = new Flow<List<? extends RecurringTransactionItem>>(activeRecurring, this) { // from class: com.example.data.repository.TakaPulseRepository$special$$inlined$map$7
            final Flow $this_unsafeTransform$inlined;
            final TakaPulseRepository this$0;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.example.data.repository.TakaPulseRepository$special$$inlined$map$7$2, reason: invalid class name */
            /* loaded from: /tmp/apk_res/resources/classes10.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final FlowCollector $this_unsafeFlow;
                final TakaPulseRepository this$0;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.example.data.repository.TakaPulseRepository$special$$inlined$map$7$2", f = "TakaPulseRepository.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1\\1\\49\\0"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.example.data.repository.TakaPulseRepository$special$$inlined$map$7$2$1, reason: invalid class name */
                /* loaded from: /tmp/apk_res/resources/classes10.dex */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;
                    final AnonymousClass2 this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(AnonymousClass2 anonymousClass2, Continuation continuation) {
                        super(continuation);
                        this.this$0 = anonymousClass2;
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.emit(null, (Continuation) this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, TakaPulseRepository takaPulseRepository) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = takaPulseRepository;
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof com.example.data.repository.TakaPulseRepository$special$$inlined$map$7.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L14
                        r0 = r8
                        com.example.data.repository.TakaPulseRepository$special$$inlined$map$7$2$1 r0 = (com.example.data.repository.TakaPulseRepository$special$$inlined$map$7.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r1 = r1 & r2
                        if (r1 == 0) goto L14
                        int r8 = r0.label
                        int r8 = r8 + r2
                        r0.label = r8
                        goto L19
                    L14:
                        com.example.data.repository.TakaPulseRepository$special$$inlined$map$7$2$1 r0 = new com.example.data.repository.TakaPulseRepository$special$$inlined$map$7$2$1
                        r0.<init>(r6, r8)
                    L19:
                        java.lang.Object r8 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        switch(r2) {
                            case 0: goto L3e;
                            case 1: goto L2c;
                            default: goto L24;
                        }
                    L24:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L2c:
                        int r7 = r0.I$0
                        java.lang.Object r7 = r0.L$3
                        kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                        java.lang.Object r7 = r0.L$2
                        java.lang.Object r7 = r0.L$1
                        com.example.data.repository.TakaPulseRepository$special$$inlined$map$7$2$1 r7 = (com.example.data.repository.TakaPulseRepository$special$$inlined$map$7.AnonymousClass2.AnonymousClass1) r7
                        java.lang.Object r7 = r0.L$0
                        kotlin.ResultKt.throwOnFailure(r8)
                        goto L99
                    L3e:
                        kotlin.ResultKt.throwOnFailure(r8)
                        kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
                        r2 = r0
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        r2 = r7
                        java.util.List r2 = (java.util.List) r2
                        java.lang.Iterable r2 = (java.lang.Iterable) r2
                        java.util.ArrayList r3 = new java.util.ArrayList
                        r4 = 10
                        int r4 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r4)
                        r3.<init>(r4)
                        java.util.Collection r3 = (java.util.Collection) r3
                        java.util.Iterator r2 = r2.iterator()
                    L5c:
                        boolean r4 = r2.hasNext()
                        if (r4 == 0) goto L72
                        java.lang.Object r4 = r2.next()
                        com.example.data.local.RecurringTransactionEntity r4 = (com.example.data.local.RecurringTransactionEntity) r4
                        com.example.data.repository.TakaPulseRepository r5 = r6.this$0
                        com.example.model.RecurringTransactionItem r4 = com.example.data.repository.TakaPulseRepository.access$toDomain(r5, r4)
                        r3.add(r4)
                        goto L5c
                    L72:
                        java.util.List r3 = (java.util.List) r3
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                        r0.L$0 = r2
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                        r0.L$1 = r2
                        java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                        r0.L$2 = r7
                        java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                        r0.L$3 = r7
                        r7 = 0
                        r0.I$0 = r7
                        r7 = 1
                        r0.label = r7
                        java.lang.Object r7 = r8.emit(r3, r0)
                        if (r7 != r1) goto L99
                        return r1
                    L99:
                        kotlin.Unit r7 = kotlin.Unit.INSTANCE
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.example.data.repository.TakaPulseRepository$special$$inlined$map$7.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            {
                this.$this_unsafeTransform$inlined = activeRecurring;
                this.this$0 = this;
            }

            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object collect = this.$this_unsafeTransform$inlined.collect(new AnonymousClass2(flowCollector, this.this$0), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }
        };
    }

    public static /* synthetic */ long calculateNextDueDate$default(TakaPulseRepository takaPulseRepository, long j, RecurringFrequency recurringFrequency, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 30;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = 1;
        }
        return takaPulseRepository.calculateNextDueDate(j, recurringFrequency, i4, i2);
    }

    public static /* synthetic */ Object importCsvTransactions$default(TakaPulseRepository takaPulseRepository, List list, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return takaPulseRepository.importCsvTransactions(list, z, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object importCsvTransactions$getOrCreateAccount(java.util.List<com.example.data.local.AccountEntity> r21, com.example.data.repository.TakaPulseRepository r22, java.lang.String r23, kotlin.coroutines.Continuation<? super com.example.data.local.AccountEntity> r24) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.repository.TakaPulseRepository.importCsvTransactions$getOrCreateAccount(java.util.List, com.example.data.repository.TakaPulseRepository, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object importCsvTransactions$getOrCreateCategory(java.util.List<com.example.data.local.CategoryEntity> r20, com.example.data.repository.TakaPulseRepository r21, java.lang.String r22, com.example.model.TransactionType r23, kotlin.coroutines.Continuation<? super com.example.data.local.CategoryEntity> r24) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.repository.TakaPulseRepository.importCsvTransactions$getOrCreateCategory(java.util.List, com.example.data.repository.TakaPulseRepository, java.lang.String, com.example.model.TransactionType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object manuallyProcessRecurringTransaction$default(TakaPulseRepository takaPulseRepository, long j, long j2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j2 = System.currentTimeMillis();
        }
        return takaPulseRepository.manuallyProcessRecurringTransaction(j, j2, continuation);
    }

    public static /* synthetic */ Object processDueRecurringTransactions$default(TakaPulseRepository takaPulseRepository, long j, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            j = System.currentTimeMillis();
        }
        return takaPulseRepository.processDueRecurringTransactions(j, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AccountItem toDomain(AccountEntity accountEntity) {
        Object obj;
        long id = accountEntity.getId();
        String name = accountEntity.getName();
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(AccountType.valueOf(accountEntity.getType()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        AccountType accountType = AccountType.OTHER;
        if (Result.isFailure-impl(obj)) {
            obj = accountType;
        }
        return new AccountItem(id, name, (AccountType) obj, accountEntity.getBalance(), accountEntity.getIconName(), accountEntity.getColorHex(), accountEntity.isDefault(), accountEntity.getAccountNumber());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CategoryItem toDomain(CategoryEntity categoryEntity) {
        Object obj;
        long id = categoryEntity.getId();
        String name = categoryEntity.getName();
        String nameBn = categoryEntity.getNameBn();
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(TransactionType.valueOf(categoryEntity.getType()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        TransactionType transactionType = TransactionType.EXPENSE;
        if (Result.isFailure-impl(obj)) {
            obj = transactionType;
        }
        return new CategoryItem(id, name, nameBn, (TransactionType) obj, categoryEntity.getIconName(), categoryEntity.getColorHex(), categoryEntity.isCustom());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DebtItem toDomain(DebtEntity debtEntity) {
        Object obj;
        long id = debtEntity.getId();
        String personName = debtEntity.getPersonName();
        String phone = debtEntity.getPhone();
        double amount = debtEntity.getAmount();
        double remainingAmount = debtEntity.getRemainingAmount();
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(DebtType.valueOf(debtEntity.getType()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        DebtType debtType = DebtType.LENT_TO_RECEIVE;
        if (Result.isFailure-impl(obj)) {
            obj = debtType;
        }
        return new DebtItem(id, personName, phone, amount, remainingAmount, (DebtType) obj, debtEntity.getDueDate(), debtEntity.getTimestamp(), debtEntity.getNotes(), debtEntity.isSettled(), debtEntity.getHasReminder(), debtEntity.getReminderTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RecurringTransactionItem toDomain(RecurringTransactionEntity recurringTransactionEntity) {
        Object obj;
        Object obj2;
        long id = recurringTransactionEntity.getId();
        String title = recurringTransactionEntity.getTitle();
        double amount = recurringTransactionEntity.getAmount();
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(TransactionType.valueOf(recurringTransactionEntity.getType()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        TransactionType transactionType = TransactionType.EXPENSE;
        if (Result.isFailure-impl(obj)) {
            obj = transactionType;
        }
        TransactionType transactionType2 = (TransactionType) obj;
        long categoryId = recurringTransactionEntity.getCategoryId();
        String categoryName = recurringTransactionEntity.getCategoryName();
        long accountId = recurringTransactionEntity.getAccountId();
        String accountName = recurringTransactionEntity.getAccountName();
        try {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.constructor-impl(RecurringFrequency.valueOf(recurringTransactionEntity.getFrequency()));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        RecurringFrequency recurringFrequency = RecurringFrequency.MONTHLY;
        if (Result.isFailure-impl(obj2)) {
            obj2 = recurringFrequency;
        }
        return new RecurringTransactionItem(id, title, amount, transactionType2, categoryId, categoryName, accountId, accountName, (RecurringFrequency) obj2, recurringTransactionEntity.getIntervalDays(), recurringTransactionEntity.getDayOfMonth(), recurringTransactionEntity.getStartDate(), recurringTransactionEntity.getNextDueDate(), recurringTransactionEntity.getLastProcessedDate(), recurringTransactionEntity.getAutoDeduct(), recurringTransactionEntity.isActive(), recurringTransactionEntity.getNote(), recurringTransactionEntity.getTotalOccurrencesProcessed());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SavingsGoalItem toDomain(SavingsGoalEntity savingsGoalEntity) {
        return new SavingsGoalItem(savingsGoalEntity.getId(), savingsGoalEntity.getTitle(), savingsGoalEntity.getTargetAmount(), savingsGoalEntity.getSavedAmount(), savingsGoalEntity.getTargetDate(), savingsGoalEntity.getCategoryBucket(), savingsGoalEntity.getColorHex(), savingsGoalEntity.getIconName(), savingsGoalEntity.getNotes(), savingsGoalEntity.isCompleted(), savingsGoalEntity.getCreatedAt());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TransactionItem toDomain(TransactionEntity transactionEntity) {
        Object obj;
        long id = transactionEntity.getId();
        String title = transactionEntity.getTitle();
        double amount = transactionEntity.getAmount();
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(TransactionType.valueOf(transactionEntity.getType()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        TransactionType transactionType = TransactionType.EXPENSE;
        if (Result.isFailure-impl(obj)) {
            obj = transactionType;
        }
        return new TransactionItem(id, title, amount, (TransactionType) obj, transactionEntity.getCategoryId(), transactionEntity.getCategoryName(), transactionEntity.getAccountId(), transactionEntity.getAccountName(), transactionEntity.getToAccountId(), transactionEntity.getToAccountName(), transactionEntity.getTimestamp(), transactionEntity.getNote(), transactionEntity.isAiGenerated());
    }

    private final AccountEntity toEntity(AccountItem accountItem) {
        return new AccountEntity(accountItem.getId(), accountItem.getName(), accountItem.getType().name(), accountItem.getBalance(), accountItem.getIconName(), accountItem.getColorHex(), accountItem.isDefault(), accountItem.getAccountNumber());
    }

    private final CategoryEntity toEntity(CategoryItem categoryItem) {
        return new CategoryEntity(categoryItem.getId(), categoryItem.getName(), categoryItem.getNameBn(), categoryItem.getType().name(), categoryItem.getIconName(), categoryItem.getColorHex(), categoryItem.isCustom());
    }

    private final DebtEntity toEntity(DebtItem debtItem) {
        return new DebtEntity(debtItem.getId(), debtItem.getPersonName(), debtItem.getPhone(), debtItem.getAmount(), debtItem.getRemainingAmount(), debtItem.getType().name(), debtItem.getDueDate(), debtItem.getTimestamp(), debtItem.getNotes(), debtItem.isSettled(), debtItem.getHasReminder(), debtItem.getReminderTimeMillis());
    }

    private final RecurringTransactionEntity toEntity(RecurringTransactionItem recurringTransactionItem) {
        return new RecurringTransactionEntity(recurringTransactionItem.getId(), recurringTransactionItem.getTitle(), recurringTransactionItem.getAmount(), recurringTransactionItem.getType().name(), recurringTransactionItem.getCategoryId(), recurringTransactionItem.getCategoryName(), recurringTransactionItem.getAccountId(), recurringTransactionItem.getAccountName(), recurringTransactionItem.getFrequency().name(), recurringTransactionItem.getIntervalDays(), recurringTransactionItem.getDayOfMonth(), recurringTransactionItem.getStartDate(), recurringTransactionItem.getNextDueDate(), recurringTransactionItem.getLastProcessedDate(), recurringTransactionItem.getAutoDeduct(), recurringTransactionItem.isActive(), recurringTransactionItem.getNote(), recurringTransactionItem.getTotalOccurrencesProcessed());
    }

    private final SavingsGoalEntity toEntity(SavingsGoalItem savingsGoalItem) {
        return new SavingsGoalEntity(savingsGoalItem.getId(), savingsGoalItem.getTitle(), savingsGoalItem.getTargetAmount(), savingsGoalItem.getSavedAmount(), savingsGoalItem.getTargetDate(), savingsGoalItem.getCategoryBucket(), savingsGoalItem.getColorHex(), savingsGoalItem.getIconName(), savingsGoalItem.getNotes(), savingsGoalItem.isCompleted(), savingsGoalItem.getCreatedAt());
    }

    private final TransactionEntity toEntity(TransactionItem transactionItem) {
        return new TransactionEntity(transactionItem.getId(), transactionItem.getTitle(), transactionItem.getAmount(), transactionItem.getType().name(), transactionItem.getCategoryId(), transactionItem.getCategoryName(), transactionItem.getAccountId(), transactionItem.getAccountName(), transactionItem.getToAccountId(), transactionItem.getToAccountName(), transactionItem.getTimestamp(), transactionItem.getNote(), transactionItem.isAiGenerated());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x008e. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0022. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object addTransaction(com.example.model.TransactionItem r12, kotlin.coroutines.Continuation<? super java.lang.Long> r13) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.repository.TakaPulseRepository.addTransaction(com.example.model.TransactionItem, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final long calculateNextDueDate(long baseTimestamp, RecurringFrequency frequency, int intervalDays, int dayOfMonth) {
        Intrinsics.checkNotNullParameter(frequency, "frequency");
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(baseTimestamp);
        switch (WhenMappings.$EnumSwitchMapping$1[frequency.ordinal()]) {
            case 1:
                calendar.add(6, 1);
                break;
            case 2:
                calendar.add(3, 1);
                break;
            case 3:
                calendar.add(2, 1);
                if (1 <= dayOfMonth && dayOfMonth < 32) {
                    calendar.set(5, RangesKt.coerceAtMost(dayOfMonth, calendar.getActualMaximum(5)));
                    break;
                }
                break;
            case 4:
                calendar.add(1, 1);
                break;
            case 5:
                if (intervalDays <= 0) {
                    intervalDays = 30;
                }
                calendar.add(6, intervalDays);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return calendar.getTimeInMillis();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0026. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0096 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object clearAllDemoDataAndResetToZero(kotlin.coroutines.Continuation<? super kotlin.Unit> r26) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.repository.TakaPulseRepository.clearAllDemoDataAndResetToZero(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object deleteAccount(AccountItem accountItem, Continuation<? super Unit> continuation) {
        Object deleteAccount = this.accountDao.deleteAccount(toEntity(accountItem), continuation);
        return deleteAccount == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? deleteAccount : Unit.INSTANCE;
    }

    public final Object deleteBudget(BudgetItem budgetItem, Continuation<? super Unit> continuation) {
        Object deleteBudget = this.budgetDao.deleteBudget(new BudgetEntity(budgetItem.getId(), budgetItem.getCategoryId(), budgetItem.getCategoryName(), budgetItem.getMonthlyLimit(), budgetItem.getMonthYear()), continuation);
        return deleteBudget == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? deleteBudget : Unit.INSTANCE;
    }

    public final Object deleteDebt(DebtItem debtItem, Continuation<? super Unit> continuation) {
        Object deleteDebt = this.debtDao.deleteDebt(toEntity(debtItem), continuation);
        return deleteDebt == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? deleteDebt : Unit.INSTANCE;
    }

    public final Object deleteRecurring(RecurringTransactionItem recurringTransactionItem, Continuation<? super Unit> continuation) {
        Object deleteRecurring = this.recurringTransactionDao.deleteRecurring(toEntity(recurringTransactionItem), continuation);
        return deleteRecurring == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? deleteRecurring : Unit.INSTANCE;
    }

    public final Object deleteSavingsGoal(SavingsGoalItem savingsGoalItem, Continuation<? super Unit> continuation) {
        Object deleteGoal = this.savingsGoalDao.deleteGoal(toEntity(savingsGoalItem), continuation);
        return deleteGoal == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? deleteGoal : Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:26:0x005a. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0022. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00df A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object deleteTransaction(com.example.model.TransactionItem r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.repository.TakaPulseRepository.deleteTransaction(com.example.model.TransactionItem, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0028. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0229 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0171 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object depositToSavingsGoal(long r36, double r38, java.lang.Long r40, java.lang.String r41, java.lang.String r42, kotlin.coroutines.Continuation<? super java.lang.Boolean> r43) {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.repository.TakaPulseRepository.depositToSavingsGoal(long, double, java.lang.Long, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Flow<List<RecurringTransactionItem>> getActiveRecurringTransactions() {
        return this.activeRecurringTransactions;
    }

    public final Flow<List<AccountItem>> getAllAccounts() {
        return this.allAccounts;
    }

    public final Flow<List<CategoryItem>> getAllCategories() {
        return this.allCategories;
    }

    public final Flow<List<DebtItem>> getAllDebts() {
        return this.allDebts;
    }

    public final Flow<List<RecurringTransactionItem>> getAllRecurringTransactions() {
        return this.allRecurringTransactions;
    }

    public final Flow<List<SavingsGoalItem>> getAllSavingsGoals() {
        return this.allSavingsGoals;
    }

    public final Flow<List<TransactionItem>> getAllTransactions() {
        return this.allTransactions;
    }

    public final Flow<List<BudgetItem>> getBudgetsWithSpent() {
        String currentMonthYear = DateTimeUtils.INSTANCE.getCurrentMonthYear();
        Calendar calendar = Calendar.getInstance();
        calendar.set(5, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.add(2, 1);
        calendar.add(14, -1);
        return FlowKt.combine(this.budgetDao.getAllBudgets(), this.transactionDao.getTransactionsByDateRange(timeInMillis, calendar.getTimeInMillis()), new TakaPulseRepository$getBudgetsWithSpent$1(currentMonthYear, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Flow<List<CategoryItem>> getCategoriesByType(TransactionType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        final Flow<List<CategoryEntity>> categoriesByType = this.categoryDao.getCategoriesByType(type.name());
        return new Flow<List<? extends CategoryItem>>(categoriesByType, this) { // from class: com.example.data.repository.TakaPulseRepository$getCategoriesByType$$inlined$map$1
            final Flow $this_unsafeTransform$inlined;
            final TakaPulseRepository this$0;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.example.data.repository.TakaPulseRepository$getCategoriesByType$$inlined$map$1$2, reason: invalid class name */
            /* loaded from: /tmp/apk_res/resources/classes10.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final FlowCollector $this_unsafeFlow;
                final TakaPulseRepository this$0;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.example.data.repository.TakaPulseRepository$getCategoriesByType$$inlined$map$1$2", f = "TakaPulseRepository.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1\\1\\49\\0"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.example.data.repository.TakaPulseRepository$getCategoriesByType$$inlined$map$1$2$1, reason: invalid class name */
                /* loaded from: /tmp/apk_res/resources/classes10.dex */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;
                    final AnonymousClass2 this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(AnonymousClass2 anonymousClass2, Continuation continuation) {
                        super(continuation);
                        this.this$0 = anonymousClass2;
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.emit(null, (Continuation) this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, TakaPulseRepository takaPulseRepository) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = takaPulseRepository;
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof com.example.data.repository.TakaPulseRepository$getCategoriesByType$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L14
                        r0 = r8
                        com.example.data.repository.TakaPulseRepository$getCategoriesByType$$inlined$map$1$2$1 r0 = (com.example.data.repository.TakaPulseRepository$getCategoriesByType$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r1 = r1 & r2
                        if (r1 == 0) goto L14
                        int r8 = r0.label
                        int r8 = r8 + r2
                        r0.label = r8
                        goto L19
                    L14:
                        com.example.data.repository.TakaPulseRepository$getCategoriesByType$$inlined$map$1$2$1 r0 = new com.example.data.repository.TakaPulseRepository$getCategoriesByType$$inlined$map$1$2$1
                        r0.<init>(r6, r8)
                    L19:
                        java.lang.Object r8 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        switch(r2) {
                            case 0: goto L3e;
                            case 1: goto L2c;
                            default: goto L24;
                        }
                    L24:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L2c:
                        int r7 = r0.I$0
                        java.lang.Object r7 = r0.L$3
                        kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                        java.lang.Object r7 = r0.L$2
                        java.lang.Object r7 = r0.L$1
                        com.example.data.repository.TakaPulseRepository$getCategoriesByType$$inlined$map$1$2$1 r7 = (com.example.data.repository.TakaPulseRepository$getCategoriesByType$$inlined$map$1.AnonymousClass2.AnonymousClass1) r7
                        java.lang.Object r7 = r0.L$0
                        kotlin.ResultKt.throwOnFailure(r8)
                        goto L99
                    L3e:
                        kotlin.ResultKt.throwOnFailure(r8)
                        kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
                        r2 = r0
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        r2 = r7
                        java.util.List r2 = (java.util.List) r2
                        java.lang.Iterable r2 = (java.lang.Iterable) r2
                        java.util.ArrayList r3 = new java.util.ArrayList
                        r4 = 10
                        int r4 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r4)
                        r3.<init>(r4)
                        java.util.Collection r3 = (java.util.Collection) r3
                        java.util.Iterator r2 = r2.iterator()
                    L5c:
                        boolean r4 = r2.hasNext()
                        if (r4 == 0) goto L72
                        java.lang.Object r4 = r2.next()
                        com.example.data.local.CategoryEntity r4 = (com.example.data.local.CategoryEntity) r4
                        com.example.data.repository.TakaPulseRepository r5 = r6.this$0
                        com.example.model.CategoryItem r4 = com.example.data.repository.TakaPulseRepository.access$toDomain(r5, r4)
                        r3.add(r4)
                        goto L5c
                    L72:
                        java.util.List r3 = (java.util.List) r3
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                        r0.L$0 = r2
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                        r0.L$1 = r2
                        java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                        r0.L$2 = r7
                        java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                        r0.L$3 = r7
                        r7 = 0
                        r0.I$0 = r7
                        r7 = 1
                        r0.label = r7
                        java.lang.Object r7 = r8.emit(r3, r0)
                        if (r7 != r1) goto L99
                        return r1
                    L99:
                        kotlin.Unit r7 = kotlin.Unit.INSTANCE
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.example.data.repository.TakaPulseRepository$getCategoriesByType$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            {
                this.$this_unsafeTransform$inlined = categoriesByType;
                this.this$0 = this;
            }

            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object collect = this.$this_unsafeTransform$inlined.collect(new AnonymousClass2(flowCollector, this.this$0), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }
        };
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0021. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0137 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0117 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ff A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getFullBackupData(com.example.util.BackupMetadata r12, kotlin.coroutines.Continuation<? super com.example.util.BackupDataBundle> r13) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.repository.TakaPulseRepository.getFullBackupData(com.example.util.BackupMetadata, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x037a, code lost:
    
        if (r1 != null) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0229, code lost:
    
        r1 = r3;
        r3 = r4;
        r31 = null;
        r32 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0360, code lost:
    
        if (r1 != null) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0381, code lost:
    
        r19 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0383, code lost:
    
        r19 = r19 + r8.getAmount();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x037c, code lost:
    
        r19 = r1.doubleValue();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:72:0x02de. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0027. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x015a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x045e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01d5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Type inference failed for: r10v23, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0211 -> B:27:0x0216). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object importCsvTransactions(java.util.List<com.example.util.ParsedCsvTransaction> r41, boolean r42, kotlin.coroutines.Continuation<? super java.lang.Integer> r43) {
        /*
            Method dump skipped, instructions count: 1158
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.repository.TakaPulseRepository.importCsvTransactions(java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object insertAccount(AccountItem accountItem, Continuation<? super Long> continuation) {
        return this.accountDao.insertAccount(toEntity(accountItem), continuation);
    }

    public final Object insertCategory(CategoryItem categoryItem, Continuation<? super Long> continuation) {
        return this.categoryDao.insertCategory(toEntity(categoryItem), continuation);
    }

    public final Object insertDebt(DebtItem debtItem, Continuation<? super Long> continuation) {
        return this.debtDao.insertDebt(toEntity(debtItem), continuation);
    }

    public final Object insertOrUpdateBudget(BudgetItem budgetItem, Continuation<? super Long> continuation) {
        String format = new SimpleDateFormat("yyyy-MM", Locale.US).format(new Date());
        BudgetDao budgetDao = this.budgetDao;
        long id = budgetItem.getId();
        long categoryId = budgetItem.getCategoryId();
        String categoryName = budgetItem.getCategoryName();
        double monthlyLimit = budgetItem.getMonthlyLimit();
        Intrinsics.checkNotNull(format);
        return budgetDao.insertBudget(new BudgetEntity(id, categoryId, categoryName, monthlyLimit, format), continuation);
    }

    public final Object insertRecurring(RecurringTransactionItem recurringTransactionItem, Continuation<? super Long> continuation) {
        return this.recurringTransactionDao.insertRecurring(toEntity(recurringTransactionItem), continuation);
    }

    public final Object insertSavingsGoal(SavingsGoalItem savingsGoalItem, Continuation<? super Long> continuation) {
        return this.savingsGoalDao.insertGoal(toEntity(savingsGoalItem), continuation);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0029. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0282 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object manuallyProcessRecurringTransaction(long r45, long r47, kotlin.coroutines.Continuation<? super java.lang.Boolean> r49) {
        /*
            Method dump skipped, instructions count: 676
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.repository.TakaPulseRepository.manuallyProcessRecurringTransaction(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:27|28|29|30|(1:32)|33|34|40|41|42|43|44|(1:46)|47|(2:52|48)|54|(1:56)(3:57|12|13)) */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0266, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0267, code lost:
    
        r12 = kotlin.Result.Companion;
        r0 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0028. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0312 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0322 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00dc -> B:14:0x031e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00e2 -> B:14:0x031e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0313 -> B:12:0x005d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object processDueRecurringTransactions(long r46, kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> r48) {
        /*
            Method dump skipped, instructions count: 832
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.repository.TakaPulseRepository.processDueRecurringTransactions(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0021. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0116 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0106 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object restoreBackupBundle(com.example.util.BackupDataBundle r6, boolean r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.repository.TakaPulseRepository.restoreBackupBundle(com.example.util.BackupDataBundle, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object setRecurringActive(long j, boolean z, Continuation<? super Unit> continuation) {
        Object recurringActive = this.recurringTransactionDao.setRecurringActive(j, z, continuation);
        return recurringActive == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? recurringActive : Unit.INSTANCE;
    }

    public final Object updateAccount(AccountItem accountItem, Continuation<? super Unit> continuation) {
        Object updateAccount = this.accountDao.updateAccount(toEntity(accountItem), continuation);
        return updateAccount == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? updateAccount : Unit.INSTANCE;
    }

    public final Object updateDebtReminder(long j, boolean z, Long l, Continuation<? super Unit> continuation) {
        Object updateDebtReminder = this.debtDao.updateDebtReminder(j, z, l, continuation);
        return updateDebtReminder == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? updateDebtReminder : Unit.INSTANCE;
    }

    public final Object updateDebtSettlement(long j, double d, double d2, Continuation<? super Unit> continuation) {
        double coerceAtLeast = RangesKt.coerceAtLeast(d2 - d, 0.0d);
        Object updateDebtSettlement = this.debtDao.updateDebtSettlement(j, coerceAtLeast, coerceAtLeast <= 0.001d, continuation);
        return updateDebtSettlement == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? updateDebtSettlement : Unit.INSTANCE;
    }

    public final Object updateRecurring(RecurringTransactionItem recurringTransactionItem, Continuation<? super Unit> continuation) {
        Object updateRecurring = this.recurringTransactionDao.updateRecurring(toEntity(recurringTransactionItem), continuation);
        return updateRecurring == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? updateRecurring : Unit.INSTANCE;
    }

    public final Object updateSavingsGoal(SavingsGoalItem savingsGoalItem, Continuation<? super Unit> continuation) {
        Object updateGoal = this.savingsGoalDao.updateGoal(toEntity(savingsGoalItem), continuation);
        return updateGoal == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? updateGoal : Unit.INSTANCE;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0028. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x021e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0171 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object withdrawFromSavingsGoal(long r37, double r39, java.lang.Long r41, java.lang.String r42, java.lang.String r43, kotlin.coroutines.Continuation<? super java.lang.Boolean> r44) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.repository.TakaPulseRepository.withdrawFromSavingsGoal(long, double, java.lang.Long, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
