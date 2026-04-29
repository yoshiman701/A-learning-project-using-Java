import { describe, it, vi, beforeEach, expect } from 'vitest';
import ExpressRepoTestService from '../src/service/expressRepoTestService'; // 実際のパスに置き換えてください
import { api } from '../src/common/hhttp-utils';

// モックの設定
vi.mock('../src/common/hhttp-utils', () => {
  return {
    api: vi.fn(),
  };
});

import { useToast } from 'vue-toast-notification';

vi.mock('vue-toast-notification', () => {
  return {
    useToast: () => ({
      error: vi.fn(),
      success: vi.fn(),
    }),
  };
});

describe('ExpressRepoTestService', () => {
  const mockApi = api// as jest.Mock;
  const toast = useToast();

  beforeEach(() => {
    vi.clearAllMocks();
  });

  describe('expressRepoGetData', () => {
    it('should return data when API call is successful', async () => {
      const mockData = [{ id: 1, name: 'Test' }];
      api.mockReturnValue({
        get: vi.fn().mockResolvedValue({ data: mockData }),
      } as any);

      const result = await ExpressRepoTestService.expressRepoGetData();
      expect(mockApi().get).toHaveBeenCalledWith('expressRepoTest/repoGetCustomer');
      expect(result).toEqual(mockData);
    });
  })
})