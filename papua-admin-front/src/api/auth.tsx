export const obtainAccessToken = async (body: AuthorizationRequest): Promise<AuthorizationResponse> => {
  const res = await fetch('http://localhost:8080/auth/signin', {
    method: 'post',
    body: JSON.stringify(body),
    headers: { 'Content-Type': 'application/json', Accept: 'application/json' }
  });
  return await res.json() as AuthorizationResponse;
};

export interface AuthorizationRequest {
  username: string;
  password: string;
}

export interface AuthorizationResponse {
  access_token: string;
  name: string;
}
