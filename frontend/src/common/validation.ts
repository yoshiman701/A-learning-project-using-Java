export const userNameRules = [
  (value: string) => {
    if (value?.length >= 3) return true;
    return '3文字以上で';
  },
  (value: string) => {
    if (value?.length < 10) return true;
    return '10文字以下で';
  },
];
export const passwordRules = [
  (value: string) => {
    if (/^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[!@#$%^&*()_+\-=[\]{};':"\\|,.<>/?]).{8,}$/.test(value)) return true;
    return 'パスワードは8文字以上で、大文字、小文字、数字、記号を含む必要があります';
  },
];
// 英数字
export const specialCharacterRulesA = [
  (value: string) => {
    if (/^[a-zA-Z0-9\s]+$/.test(value)) return true;
    return '特殊文字は使用できません';
  },
];

// 英数字,ひらがな、カタカナ、漢字
export const specialCharacterRules = [
  (value: string) => {
    if (value === "" || /^[\w\u3040-\u309F\u4E00-\u9FFF\u30A0-\u30FF]+$/.test(value)) return true;
    return '特殊文字又は空白は使用できません';
  },
];