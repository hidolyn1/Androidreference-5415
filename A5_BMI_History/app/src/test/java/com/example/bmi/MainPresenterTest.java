/*
 * 中文阅读说明：测试当前工程功能与行为。
 * 阅读方式：先找公开方法，再沿 Presenter / Model / Activity 调用阅读；下面的注释说明每段实现的功能。
 * 修改原则：业务字段可改名，但接口声明、实现、调用、Intent key 和 XML ID 必须同步。
 */
// 功能：把此类放入指定包；package、namespace 和相关 import 要匹配，包名不是界面文字。
package com.example.bmi;

// 功能：导入 Test，用于标记可以运行的 JUnit 测试方法；导入本身不会执行该操作。
import org.junit.Test;
// 功能：导入 List，用于保存有序的消息或历史记录集合；导入本身不会执行该操作。
import java.util.List;
// 功能：导入 *，用于当前文件下面明确调用的 * 类型操作；导入本身不会执行该操作。
import static org.junit.Assert.*;

// 功能：定义当前组件的类型与可调用操作。
public class MainPresenterTest {
    // 功能：定义当前组件的类型与可调用操作。
    private static final class Store implements BmiHistoryStore {
        // 功能：声明或准备 saves，供本组件后续读取、显示或计算使用。
        int saves;
        // 功能：声明或准备 一条测量记录，供本组件后续读取、显示或计算使用。
        BmiRecord record;
        // 功能：声明或准备 处理成功或失败的回调，供本组件后续读取、显示或计算使用。
        Callback<Void> callback;
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public void save(BmiRecord record, Callback<Void> callback) {
            saves++;
            // 功能：更新 一条测量记录，使后续操作使用这里确定的新值。
            this.record = record;
            // 功能：更新 处理成功或失败的回调，使后续操作使用这里确定的新值。
            this.callback = callback;
        }
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public void load(Callback<List<BmiRecord>> callback) { }
    }

    // 功能：定义当前组件的类型与可调用操作。
    private static final class View implements MvpMainContract.View {
        // 功能：声明或准备 身高，供本组件后续读取、显示或计算使用。
        String height = "170", weight = "65", age = "22", gender = BmiModel.FEMALE;
        // 功能：声明或准备 测量日期，供本组件后续读取、显示或计算使用。
        String date = BmiDates.today(), openedDate;
        // 功能：声明或准备 dateWarning，供本组件后续读取、显示或计算使用。
        boolean dateWarning;
        // 功能：声明或准备 invalid，供本组件后续读取、显示或计算使用。
        boolean invalid, saving, error, opened, empty, missingGender;
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public String getHeightText() { return height; }
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public String getWeightText() { return weight; }
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public String getAgeText() { return age; }
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public String getRecordDate() { return date; }
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public void setRecordDate(String value) { date = value; }
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public void showDateWarning() { dateWarning = true; }
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public boolean isGenderSelected() { return !gender.isEmpty(); }
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public String getSelectedGender() { return gender; }
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public void showEmptyWarning() { empty = true; }
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public void showGenderWarning() { missingGender = true; }
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public void showInvalidWarning() { invalid = true; }
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public void showSaving(boolean value) { saving = value; }
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public void showSaveError() { error = true; }
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public void showAbout() { }
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public void showExit() { }
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public void setHeightText(String value) { height = value; }
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public void setWeightText(String value) { weight = value; }
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public void setAgeText(String value) { age = value; }
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public void selectMale() { gender = BmiModel.MALE; }
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public void selectFemale() { gender = BmiModel.FEMALE; }
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public void clearSelection() { gender = ""; }
        // 功能：让编译器检查下面的方法确实实现了父类或接口约定，防止方法名或参数写错。
        @Override public void openReport(String h, String w, String a, String g, String d) { opened = true; openedDate = d; }
    }

    // 功能：实现 当前组件 所需的 savesBeforeNavigationAndIgnoresRepeatedTap 操作；调用方必须与其参数、返回类型保持一致。
    @Test public void savesBeforeNavigationAndIgnoresRepeatedTap() {
        // 功能：声明或准备 当前页面提供的操作接口，供本组件后续读取、显示或计算使用。
        View view = new View();
        // 功能：声明或准备 store，供本组件后续读取、显示或计算使用。
        Store store = new Store();
        // 功能：声明或准备 处理当前页面操作的 Presenter，供本组件后续读取、显示或计算使用。
        MainPresenter presenter = new MainPresenter(view, store);
        // 功能：把本次页面事件或传入数据交给 Presenter 的对应方法处理。
        presenter.onReportClicked();
        // 功能：把本次页面事件或传入数据交给 Presenter 的对应方法处理。
        presenter.onReportClicked();
        // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
        assertEquals(1, store.saves);
        // 功能：检查这一业务场景确实满足预期条件。
        assertTrue(view.saving);
        // 功能：检查非法输入或不应发生的状态没有被错误接受。
        assertFalse(view.opened);
        // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
        assertEquals(22.491349, store.record.bmi, .000001);
        // 功能：执行本组件的 store.callback.onSuccess 操作；其参数来自当前处理的数据和页面状态。
        store.callback.onSuccess(null);
        // 功能：检查这一业务场景确实满足预期条件。
        assertTrue(view.opened);
        // 功能：检查非法输入或不应发生的状态没有被错误接受。
        assertFalse(view.saving);
    }

    // 功能：实现 当前组件 所需的 saveFailureShowsErrorAndAllowsRetry 操作；调用方必须与其参数、返回类型保持一致。
    @Test public void saveFailureShowsErrorAndAllowsRetry() {
        // 功能：声明或准备 当前页面提供的操作接口，供本组件后续读取、显示或计算使用。
        View view = new View();
        // 功能：声明或准备 store，供本组件后续读取、显示或计算使用。
        Store store = new Store();
        // 功能：声明或准备 处理当前页面操作的 Presenter，供本组件后续读取、显示或计算使用。
        MainPresenter presenter = new MainPresenter(view, store);
        // 功能：把本次页面事件或传入数据交给 Presenter 的对应方法处理。
        presenter.onReportClicked();
        // 功能：执行本组件的 store.callback.onError 操作；其参数来自当前处理的数据和页面状态。
        store.callback.onError();
        // 功能：检查这一业务场景确实满足预期条件。
        assertTrue(view.error);
        // 功能：检查非法输入或不应发生的状态没有被错误接受。
        assertFalse(view.opened);
        // 功能：检查非法输入或不应发生的状态没有被错误接受。
        assertFalse(view.saving);
        // 功能：把本次页面事件或传入数据交给 Presenter 的对应方法处理。
        presenter.onReportClicked();
        // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
        assertEquals(2, store.saves);
    }

    // 功能：实现 当前组件 所需的 invalidInputsNeverReachDatabase 操作；调用方必须与其参数、返回类型保持一致。
    @Test public void invalidInputsNeverReachDatabase() {
        // 功能：声明或准备 当前页面提供的操作接口，供本组件后续读取、显示或计算使用。
        View view = new View();
        // 功能：声明或准备 store，供本组件后续读取、显示或计算使用。
        Store store = new Store();
        // 功能：声明或准备 处理当前页面操作的 Presenter，供本组件后续读取、显示或计算使用。
        MainPresenter presenter = new MainPresenter(view, store);
        view.height = "";
        // 功能：把本次页面事件或传入数据交给 Presenter 的对应方法处理。
        presenter.onReportClicked();
        // 功能：检查这一业务场景确实满足预期条件。
        assertTrue(view.empty);
        view.height = "170";
        view.gender = "";
        // 功能：把本次页面事件或传入数据交给 Presenter 的对应方法处理。
        presenter.onReportClicked();
        // 功能：检查这一业务场景确实满足预期条件。
        assertTrue(view.missingGender);
        view.gender = BmiModel.FEMALE;
        view.weight = "NaN";
        // 功能：把本次页面事件或传入数据交给 Presenter 的对应方法处理。
        presenter.onReportClicked();
        // 功能：检查这一业务场景确实满足预期条件。
        assertTrue(view.invalid);
        // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
        assertEquals(0, store.saves);
    }

    // 功能：实现 当前组件 所需的 detachedViewIsNotCalledAfterSave 操作；调用方必须与其参数、返回类型保持一致。
    @Test public void detachedViewIsNotCalledAfterSave() {
        // 功能：声明或准备 当前页面提供的操作接口，供本组件后续读取、显示或计算使用。
        View view = new View();
        // 功能：声明或准备 store，供本组件后续读取、显示或计算使用。
        Store store = new Store();
        // 功能：声明或准备 处理当前页面操作的 Presenter，供本组件后续读取、显示或计算使用。
        MainPresenter presenter = new MainPresenter(view, store);
        // 功能：把本次页面事件或传入数据交给 Presenter 的对应方法处理。
        presenter.onReportClicked();
        // 功能：把本次页面事件或传入数据交给 Presenter 的对应方法处理。
        presenter.detach();
        // 功能：执行本组件的 store.callback.onSuccess 操作；其参数来自当前处理的数据和页面状态。
        store.callback.onSuccess(null);
        // 功能：检查非法输入或不应发生的状态没有被错误接受。
        assertFalse(view.opened);
    }

    // 功能：实现 当前组件 所需的 clearInputsClearsEveryField 操作；调用方必须与其参数、返回类型保持一致。
    @Test public void clearInputsClearsEveryField() {
        // 功能：声明或准备 当前页面提供的操作接口，供本组件后续读取、显示或计算使用。
        View view = new View();
        // 功能：执行本组件的 new MainPresenter 操作；其参数来自当前处理的数据和页面状态。
        new MainPresenter(view, new Store()).onContextResetClicked();
        // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
        assertEquals("", view.height);
        // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
        assertEquals("", view.weight);
        // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
        assertEquals("", view.age);
        // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
        assertEquals("", view.gender);
    }
    // 功能：实现 当前组件 所需的 savesSelectedPastDateAndPassesItToReport 操作；调用方必须与其参数、返回类型保持一致。
    @Test public void savesSelectedPastDateAndPassesItToReport() {
        // 功能：声明或准备 当前页面提供的操作接口，供本组件后续读取、显示或计算使用。
        View view = new View();
        view.date = "2024-02-29";
        // 功能：声明或准备 store，供本组件后续读取、显示或计算使用。
        Store store = new Store();
        // 功能：执行本组件的 new MainPresenter 操作；其参数来自当前处理的数据和页面状态。
        new MainPresenter(view, store).onReportClicked();
        // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
        assertEquals("2024-02-29", store.record.date);
        // 功能：执行本组件的 store.callback.onSuccess 操作；其参数来自当前处理的数据和页面状态。
        store.callback.onSuccess(null);
        // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
        assertEquals("2024-02-29", view.openedDate);
    }

    // 功能：实现 当前组件 所需的 invalidOrFutureDateNeverReachesDatabase 操作；调用方必须与其参数、返回类型保持一致。
    @Test public void invalidOrFutureDateNeverReachesDatabase() {
        // 功能：逐个处理这里的记录、刻度或测试样例，完成下方循环操作。
        for (String date : new String[]{"2025-02-29", "9999-01-01", "2026-1-01", ""}) {
            // 功能：声明或准备 当前页面提供的操作接口，供本组件后续读取、显示或计算使用。
            View view = new View();
            view.date = date;
            // 功能：声明或准备 store，供本组件后续读取、显示或计算使用。
            Store store = new Store();
            // 功能：执行本组件的 new MainPresenter 操作；其参数来自当前处理的数据和页面状态。
            new MainPresenter(view, store).onReportClicked();
            // 功能：检查这一业务场景确实满足预期条件。
            assertTrue(view.dateWarning);
            // 功能：检查实际计算或读取的结果与预期值一致，防止同类问题回归。
            assertEquals(0, store.saves);
        }
    }

}
