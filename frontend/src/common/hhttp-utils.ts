import axios from 'axios';

export const apiTest = axios.create({
  baseURL: 'http://localhost:3001/',
  // timeout: 2000,
  // headers: {
  //   'Content-type': 'application/json',
  //   Authorization: `Bearer ${
  //     JSON.parse(
  //       sessionStorage.getItem('userData') ??
  //         JSON.stringify(`{userName: '', token: ''}`),
  //     ).token
  //   }`,
  // },
});
// getのみauthは入れなくて良い
// const userDataStr = sessionStorage.getItem('userData');
// const userData = userDataStr
//   ? JSON.parse(userDataStr)
//   : { auth: '', token: '' };
export const api = () => {
  const userData: { auth: string; token: string } = JSON.parse(
    sessionStorage.getItem('userData') ??
      JSON.stringify(`{auth: '', token: ''}`),
  );
  const auth = userData.auth;
  const headers: Record<string, string> = {
    'Content-Type': 'application/json',
  };

  if (userData.token) {
    headers['Authorization'] = `Bearer ${userData.token}`;
  }
  return axios.create({
    params: {
      // 権限認証に使用する
      auth: auth,
    },
    withCredentials: true, // cookieをバックエンドで取得する設定
    baseURL: 'http://localhost:3001/',
    timeout: 2000,
    headers: headers,
  });
};

export const javaapi = () => {
  const userData: { auth: string; token: string } = JSON.parse(
    sessionStorage.getItem('userData') ??
      JSON.stringify(`{auth: '', token: ''}`),
  );
  // const csrfToken: string =
  //   sessionStorage.getItem('csrf') ?? JSON.stringify(`{'XSRF-TOKEN': ''}`);
  
  const auth = userData.auth;
  const headers: Record<string, string> = {
    'Content-Type': 'application/json',
  };
  //headers['XSRF-TOKEN'] = csrfToken
  if (userData.token) {
    headers['Authorization'] = `Bearer ${userData.token}`;
  }
  return axios.create({
    params: {
      // 権限認証に使用する
      auth: auth,
    },
    withCredentials: true, // cookieをバックエンドで取得する設定
    baseURL: 'http://localhost:8080/',
    timeout: 2000,
    headers: headers,
  });
};
