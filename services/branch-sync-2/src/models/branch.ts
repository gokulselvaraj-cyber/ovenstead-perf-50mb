export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Branch {
  id: string;
  limitAmount: number;
  status: string;
  approvedBy?: string;
  effectiveDate: string;
  score: number;
  customerId?: string;
  externalId: string;
  region: string;
  productCode?: string;
  currency: string;
  ratePercent: number;
  updatedAt?: string;
  branchCode: string;
  amount: number;
  active?: boolean;
  accountId: string;
  riskBand: string;
  expiryDate?: string;
  term: number;
  reasonCode: string;
  feeAmount?: number;
  createdAt: string;
  dueDate: string;
  priority?: number;
  reference: string;
  channel: string;
  attempts?: number;
  note: string;
}
