export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Branch {
  id: string;
  riskBand: string;
  customerId: string;
  branchCode?: string;
  region: string;
  amount: number;
  dueDate?: string;
  externalId: string;
  reference: string;
  attempts?: number;
  status: string;
  accountId: string;
  channel?: string;
  productCode: string;
  active: boolean;
  updatedAt?: string;
  ratePercent: number;
  currency: string;
  expiryDate?: string;
  createdAt: string;
  reasonCode: string;
  limitAmount?: number;
  score: number;
  approvedBy: string;
  term?: number;
  note: string;
  effectiveDate: string;
  priority?: number;
  feeAmount: number;
}
