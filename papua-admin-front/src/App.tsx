import React, { FormEvent, useState } from 'react';
import { AuthorizationRequest, obtainAccessToken } from "./api/auth";

const App: React.FC = () => {
  const initialCredentials = { username: '', password: '' };
  const [userCredentials, setUserCredentials] = useState<AuthorizationRequest>(initialCredentials);

  const onUsernameChange = (username: string) => setUserCredentials({ ...userCredentials, username });
  const onPasswordChange = (password: string) => setUserCredentials({ ...userCredentials, password });

  const handleSubmit = async (e: FormEvent) => {
    e.preventDefault();
    console.log(`${ userCredentials }`);
    console.log(await obtainAccessToken(userCredentials))
  };

  return (
    <div>
      <form onSubmit={ handleSubmit }>
        <label>
          Username:
          <input
            type="text"
            value={ userCredentials.username }
            onChange={ e => onUsernameChange(e.target.value) }
          />
        </label>
        <br/>
        <label>
          Password:
          <input
            type="password"
            value={ userCredentials.password }
            onChange={ e => onPasswordChange(e.target.value) }
          />
        </label>
        <br/>
        <input type="submit" value="Sing in"/>
      </form>
    </div>
  );
};

export default App;
