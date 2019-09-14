import React, { useState } from 'react';
import SignIn from "./components/signin.component";

const App: React.FC = () => {
  const [authorization, setAuthorization] = useState<Authorization | undefined>(undefined);

  console.log(authorization);

  return (
    <div>
      { !!authorization ? (
        <div>Loged in as: { authorization.username }</div>
      ) : (
        <SignIn onSignIn={setAuthorization} />
      ) }
    </div>
  );
};

export default App;

export interface Authorization {
  accessToken: string;
  username: string;
}
