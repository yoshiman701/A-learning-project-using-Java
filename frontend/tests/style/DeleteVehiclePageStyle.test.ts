// @vitest-environment jsdom
import { describe, it, expect } from 'vitest';
import { mount } from '@vue/test-utils';
import DeleteVehiclePageStyle from '../../src/components/Dialog/DeleteVehiclePageStyle.vue';

describe('DeleteVehiclePageStyle', () => {
  it('正しくレンダリングされること', () => {
    const catchData = {
      vehicle_id: '1234',
      vehicle_name: 'Test Vehicle',
      maker_name: 'Test Maker',
      update_date: new Date('2023-10-01').toISOString(),
    };
    const wrapper = mount(DeleteVehiclePageStyle, {
      props: {
        catchData,
      },
    });
    
    // vehicle_idの表示確認
    const idField = wrapper.find('[data-testid="vehicle_id"]')
    const inputIdField = idField.element.querySelector('input');
    const inputIdValue = inputIdField?.value;
    expect(inputIdValue).toBe(catchData.vehicle_id);
    expect(inputIdField?.disabled).toBe(true);
    
    // // 車名の表示確認
    const nameField = wrapper.find('[data-testid="vehicle_name"]')
    const inputNameField = nameField.element.querySelector('input');
    const inputNameValue = inputNameField?.value;
    expect(inputNameValue).toBe(catchData.vehicle_name);
    expect(inputNameField?.disabled).toBe(true);

    // // メーカー名の表示確認
    const makerField = wrapper.find('[data-testid="maker_name"]')
    const inputMakerElement = makerField.element.querySelector('input');
    const inputMakerValue = inputMakerElement?.value;
    expect(inputMakerValue).toBe(catchData.maker_name);
    expect(inputMakerElement?.disabled).toBe(true);

    // // 更新日表示確認
    const updateField = wrapper.find('[data-testid="update_date"]')
    const inputUpdateElement = updateField.element.querySelector('input');
    const inputUpdateValue = inputUpdateElement?.value;
    expect(inputUpdateValue).toBe(catchData.update_date);
    expect(inputUpdateElement?.disabled).toBe(true);
  });
  // https://qiita.com/mkthrkw/items/108117e551e57ecc07b2
  it('削除ボタンをクリックしたときにdeleteDataイベントが発火する', async () => {
    // テスト用のpropsを準備
    const catchData = {
      vehicle_id: '123',
      vehicle_name: 'Test Vehicle',
      maker_name: 'Test Maker',
      update_date: new Date('2023-10-01'),
    };

    // コンポーネントをマウント
    const wrapper = mount(DeleteVehiclePageStyle, {
      props: {
        catchData,
      },
    });

    // 削除ボタンを見つけてクリック
    const deleteButton = wrapper.find('button'); // もしくは適切なセレクタに変更
    await deleteButton.trigger('click');
    // イベントが発火したかを検証
    const emittedEvents = wrapper.emitted();

    // deleteDataイベントが発火しているか確認
    expect(emittedEvents).toHaveProperty('deleteData');

    // もし複数回発火している場合は、その回数も確認可能
    expect(emittedEvents.deleteData.length).toBe(1);

    // 発火時の引数も確認したい場合
    const eventPayload = emittedEvents.deleteData[0];
    // 例：payloadにcatchDataが含まれているか
    expect(eventPayload).toContainEqual(
      expect.objectContaining({
        vehicle_id: '123',
      }),
    );
  });
});
