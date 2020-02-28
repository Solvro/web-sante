// import React, { FormEvent, ReactElement, useState } from "react";
// import { AuthorizationRequest, AuthorizationResponse, obtainAccessToken } from "../api/auth";
// import { Authorization } from "../App";
//
// const SignIn = ({ onSignIn }: Props): ReactElement => {
//   const initialCredentials = { username: '', password: '' };
//   const [userCredentials, setUserCredentials] = useState<AuthorizationRequest>(initialCredentials);
//
//   const onUsernameChange = (username: string) => setUserCredentials({ ...userCredentials, username });
//   const onPasswordChange = (password: string) => setUserCredentials({ ...userCredentials, password });
//
//   const handleSubmit = async (e: FormEvent) => {
//     e.preventDefault();
//     onSignIn(await obtainAccessToken(userCredentials) as Authorization);
//   };
//
//   return (
//     <div>
//       <form onSubmit={ handleSubmit }>
//         <label>
//           Username:
//           <input
//             type="text"
//             value={userCredentials.username}
//             onChange={ e => onUsernameChange(e.target.value) }
//           />
//         </label>
//         <br/>
//         <label>
//           Password:
//           <input
//             type="password"
//             value={ userCredentials.password }
//             onChange={ e => onPasswordChange(e.target.value) }
//           />
//         </label>
//         <br/>
//         <input type="submit" value="Sing in"/>
//       </form>
//     </div>
//   );
// };
//
// export default SignIn;
//
// export interface Props {
//   onSignIn: (authorization: AuthorizationResponse) => void;
// }

import React, {ChangeEvent, Component, FormEvent} from "react";
import {login} from '../api/authActions';
import {RouteComponentProps} from "react-router-dom";

export interface LoginState {
  username?: string,
  password?: string,
}

export default class SignIn extends Component<RouteComponentProps, LoginState> {

  state: LoginState = {
    username: "",
    password: ""
  };

  onSubmit = (event: FormEvent<HTMLFormElement>) => {
    event.preventDefault();
    login(this.state)
        .then( () => this.props.history.push('/'));
  };

  onChange = (event: ChangeEvent<HTMLInputElement>): void => {
    this.setState({
      [event.target.id]: event.target.value
    });
  };

  render() {
    return (
        <div className="container">
          <div className="row">
            <h4 className="center">Sign in</h4>
            <form className="col s6 offset-s3" onSubmit={this.onSubmit}>
              <div className="row">
                <div className="input-field col s12">
                  <label htmlFor="username">Login</label>
                  <input id="username" type="text" className="validate" onChange={this.onChange}/>
                </div>
              </div>
              <div className="row">
                <div className="input-field col s12">
                  <label htmlFor="password">Password</label>
                  <input id="password" type="password" className="validate" onChange={this.onChange}/>
                </div>
              </div>
              <button className="btn waves-effect waves-light" type="submit" name="action">Sign in!</button>
            </form>
          </div>
        </div>

    );
  }
};

