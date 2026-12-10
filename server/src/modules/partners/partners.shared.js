const ApiError = require('../../utils/api-error');
const { validateEmail } = require('../../utils/contact-validation');

function normalizeSearchTerm(keyword) {
  return `%${String(keyword || '').trim()}%`;
}

function mapPartnerRow(row) {
  return {
    ...row,
    isActive: Boolean(row.isActive),
  };
}

function validateRequiredPartnerFields(payload, entityName) {
  if (!payload.code || !payload.phone) {
    throw new ApiError(400, `${entityName} code and phone are required`);
  }
  if (!/^\+?\d{8,15}$/.test(String(payload.phone).trim())) {
    throw new ApiError(400, 'Số điện thoại phải có từ 8 đến 15 chữ số.');
  }
  if (payload.email) {
    validateEmail(payload.email);
  }
}

module.exports = {
  normalizeSearchTerm,
  mapPartnerRow,
  validateRequiredPartnerFields,
};
