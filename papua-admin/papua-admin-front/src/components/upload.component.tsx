import React, {Component} from "react";
import isSignedIn from "../utils/isSignedIn";
import Error from "./error.component";


export default class Upload extends Component {

    render() {
        if (isSignedIn()) {

            return (

                <p>Upload!</p>
            )
        } else {
            return (
                <div className="container">
                    <Error message={'401 Unauthorized'}/>
                </div>
            )
        }
    }
};

