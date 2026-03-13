<?php

namespace App\Models;

class AppResponse
{
  public $status;
  public $message;

  function __construct($status, $message) {
      $this->status  = $status;
      $this->message = $message;
  }

  function set_status($status){
    $this->status=$status;
  }

  function get_status(){
    return $this->status;
  }

  function set_message($message){
      $this->message=$message;
  }

  function get_message(){
      return $this->message;
  }
}
