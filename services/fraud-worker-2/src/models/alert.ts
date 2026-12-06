export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Alert {
  id: string;
  reasonCode: string;
  customerId: string;
  region?: string;
  expiryDate: string;
  currency: string;
  accountId?: string;
  ratePercent: number;
  externalId: string;
  status?: string;
  branchCode: string;
  limitAmount: number;
  priority?: number;
  score: number;
  amount: number;
  attempts?: number;
  term: number;
  feeAmount: number;
  reference?: string;
  productCode: string;
  channel: string;
  updatedAt?: string;
  active: boolean;
  dueDate: string;
  createdAt?: string;
  approvedBy: string;
  riskBand: string;
  note?: string;
  effectiveDate: string;
}
