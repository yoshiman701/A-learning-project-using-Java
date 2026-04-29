import { describe, it, expect, vi } from 'vitest'
import { mount } from '@vue/test-utils'
import UpdateApiVue from '../src/components/Dialog/UpdateApiVue.vue' 
import javaTest from '../src/service/javaTest'
vi.mock('../../service/javaTest', () => ({
  javadeletedata: vi.fn(),
}));
const userData = { id: 1, name: "Test User", password: "Test Password", auth: "1"}
const vehicleData = {
      vehicle_id: '1234',
      vehicle_name: 'Test Vehicle',
      maker_name: 'Test Maker',
      update_date: new Date('2023-10-01').toISOString(),
    };

describe('UpdateApiVue', () => {
    // 条件分岐のテスト
  it('renders DeletePageStyle when catchDataType is "A"', () => {
    const wrapper = mount(UpdateApiVue, {
      props: {
        catchData: userData,
        catchDataType: 'A'
      }
    })
    expect(wrapper.findComponent({ name: 'DeletePageStyle' }).exists()).toBe(true)
    expect(wrapper.findComponent({ name: 'UpdateVehiclePageStyle' }).exists()).toBe(false)
  })

  it('renders UpdateVehiclePageStyle when catchDataType is "B"', () => {
    const wrapper = mount(UpdateApiVue, {
      props: {
        catchData: vehicleData,
        catchDataType: 'B'
      }
    })
    expect(wrapper.findComponent({ name: 'UpdateVehiclePageStyle' }).exists()).toBe(true)
    expect(wrapper.findComponent({ name: 'DeletePageStyle' }).exists()).toBe(false)
  })

  it('updateDataが呼ばれたとき、javadeletedataが呼ばれること', async () => {
     // コンポーネントをマウント
    const wrapper = mount(UpdateApiVue, {
      props: {
        catchData: vehicleData,
        catchDataType: 'B'
      }
    })

    // モック関数を取得
    const { javadeletedata } = javaTest

    // updateDataメソッドを呼び出す
    await wrapper.vm.updateData()

    // javadeletedataが呼ばれたかを検証
    expect(javadeletedata).toHaveBeenCalled()
  });

  // it('データがundefinedの場合、何も呼ばれないこと', async () => {
  
  // });
})

