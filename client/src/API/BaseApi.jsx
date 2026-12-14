import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';

export const baseApi = createApi({
  reducerPath: 'api',
  baseQuery: fetchBaseQuery({ 
    baseUrl: 'http://localhost:8080/api',
    prepareHeaders: (headers) => {
      // שינוי כאן: קוראים את הטוקן מ-sessionStorage
      const token = sessionStorage.getItem('token');
      if (token) {
        headers.set('authorization', `Bearer ${token}`);
      }
      return headers;
    },
  }),
  tagTypes: ['Scooter', 'Task', 'Worker'],
  endpoints: () => ({}),
});